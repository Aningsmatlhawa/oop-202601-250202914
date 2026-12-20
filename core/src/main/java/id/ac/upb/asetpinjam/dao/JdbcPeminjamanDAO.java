package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/** Implementasi PeminjamanDAO dengan JDBC. Aset dibaca lewat AsetDAO agar objeknya dibuat AsetFactory. */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> koneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(Supplier<Connection> koneksi, AsetDAO asetDao) {
        this.koneksi = koneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman p) {
        String sql = "INSERT INTO peminjaman (id, peminjam_id, aset_kode, mulai, selesai, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getId());
            ps.setString(2, p.getPeminjam().id());
            ps.setString(3, p.getAset().getKode());
            ps.setTimestamp(4, Timestamp.valueOf(p.getMulai()));
            ps.setTimestamp(5, Timestamp.valueOf(p.getSelesai()));
            ps.setString(6, p.getStatus().name());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan peminjaman " + p.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = "SELECT pm.id, pm.peminjam_id, pj.nama AS nama_peminjam, pm.aset_kode, "
                + "pm.mulai, pm.selesai, pm.status "
                + "FROM peminjaman pm JOIN peminjam pj ON pj.id = pm.peminjam_id "
                + "WHERE pm.id = ?";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                String kodeAset = rs.getString("aset_kode");
                Aset aset = asetDao.cariByKode(kodeAset).orElseThrow(
                        () -> new DataAksesException("Aset peminjaman tidak ditemukan: " + kodeAset, null));
                Peminjam peminjam = new Peminjam(rs.getString("peminjam_id"), rs.getString("nama_peminjam"));
                Peminjaman p = new Peminjaman(
                        rs.getString("id"),
                        peminjam,
                        aset,
                        rs.getTimestamp("mulai").toLocalDateTime(),
                        rs.getTimestamp("selesai").toLocalDateTime());
                p.setStatusDariPenyimpanan(StatusPeminjaman.valueOf(rs.getString("status")));
                return Optional.of(p);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal membaca peminjaman " + id, e);
        }
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        String sql = "UPDATE peminjaman SET status = ? WHERE id = ?";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setString(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui status peminjaman " + id, e);
        }
    }
}