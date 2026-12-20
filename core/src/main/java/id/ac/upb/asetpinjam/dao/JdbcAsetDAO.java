package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;

/** Implementasi AsetDAO dengan JDBC. Hierarki aset dipetakan ke satu tabel (kolom pembeda: jenis). */
public class JdbcAsetDAO implements AsetDAO {

    private static final String KODE_UNIK_GANDA = "23505";

    private final Supplier<Connection> koneksi;

    public JdbcAsetDAO(Supplier<Connection> koneksi) {
        this.koneksi = koneksi;
    }

    @Override
    public void simpan(Aset aset) {
        String sql = "INSERT INTO aset (kode, nama, jenis, status, kondisi, kapasitas, "
                + "spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, aset);
            ps.executeUpdate();
        } catch (SQLException e) {
            if (KODE_UNIK_GANDA.equals(e.getSQLState())) {
                throw new DataAksesException("Kode aset sudah ada: " + aset.getKode(), e);
            }
            throw new DataAksesException("Gagal menyimpan aset " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, "
                + "nomor_inventaris, laboratorium, tingkat_risiko FROM aset WHERE kode = ?";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(dariBaris(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal membaca aset " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, "
                + "nomor_inventaris, laboratorium, tingkat_risiko FROM aset ORDER BY kode";
        try (Connection c = koneksi.get();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            List<Aset> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(dariBaris(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal membaca daftar aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ? WHERE kode = ?";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";
        try (Connection c = koneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset " + kode, e);
        }
    }

    private void isi(PreparedStatement ps, Aset a) throws SQLException {
        ps.setString(1, a.getKode());
        ps.setString(2, a.getNama());
        ps.setString(3, a.getJenis().name());
        ps.setString(4, a.getStatus().name());
        ps.setString(5, a.getKondisi().name());
        ps.setNull(6, Types.INTEGER);
        ps.setNull(7, Types.VARCHAR);
        ps.setNull(8, Types.VARCHAR);
        ps.setNull(9, Types.VARCHAR);
        ps.setNull(10, Types.VARCHAR);
        if (a instanceof Ruang r) {
            ps.setInt(6, r.getKapasitas());
        } else if (a instanceof Laptop l) {
            ps.setString(7, l.getSpesifikasi());
            ps.setString(8, l.getNomorInventaris());
        } else if (a instanceof AlatLab al) {
            ps.setString(9, al.getLaboratorium());
            ps.setString(10, al.getTingkatRisiko().name());
        } else {
            throw new IllegalArgumentException("Jenis aset tidak didukung: " + a.getClass().getName());
        }
    }

    private Aset dariBaris(ResultSet rs) throws SQLException {
        JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));
        String[] atribut = switch (jenis) {
            case RUANG -> new String[] {String.valueOf(rs.getInt("kapasitas"))};
            case LAPTOP -> new String[] {rs.getString("spesifikasi"), rs.getString("nomor_inventaris")};
            case ALAT_LAB -> new String[] {rs.getString("laboratorium"), rs.getString("tingkat_risiko")};
        };
        Aset aset = AsetFactory.buat(jenis, rs.getString("kode"), rs.getString("nama"), atribut);
        aset.setStatus(StatusAset.valueOf(rs.getString("status")));
        aset.setKondisi(Kondisi.valueOf(rs.getString("kondisi")));
        return aset;
    }
}