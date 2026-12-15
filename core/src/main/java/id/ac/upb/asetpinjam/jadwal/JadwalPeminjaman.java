package id.ac.upb.asetpinjam.jadwal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * True jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     * Batas yang bersentuhan (selesai = mulai) tidak bentrok. Peminjaman DITOLAK/DIBATALKAN
     * tidak menempati jadwal (lihat docs/asumsi.md).
     */
    public boolean bentrok(Peminjaman baru) {
        return daftar.stream().anyMatch(p ->
            menempatiJadwal(p)
            && p.getAset().getKode().equals(baru.getAset().getKode())
            && p.getMulai().isBefore(baru.getSelesai())
            && baru.getMulai().isBefore(p.getSelesai()));
    }

    /** Keputusan: peminjaman yang DITOLAK atau DIBATALKAN tidak lagi menempati jadwal. */
    private static boolean menempatiJadwal(Peminjaman p) {
        return p.getStatus() != StatusPeminjaman.DITOLAK
            && p.getStatus() != StatusPeminjaman.DIBATALKAN;
    }

    /** Semua peminjaman, diurutkan menurut waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> salinan = new ArrayList<>(daftar);
        salinan.sort(Comparator.comparing(Peminjaman::getMulai));
        return salinan;
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new HashMap<>();
        for (Peminjaman p : daftar) {
            hasil.computeIfAbsent(p.getAset().getKode(), k -> new ArrayList<>()).add(p);
        }
        return hasil;
    }

    /** Hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * Periksa lalu tambahkan. Jika ada pemeriksaan yang gagal, jadwal tidak berubah.
     * Bentrok: PeminjamanBentrokException. Peminjam sudah memegang kuotaLaptop() laptop aktif
     * (DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi: KuotaHabisException.
     */
    public void ajukan(Peminjaman baru) {
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(baru.getAset().getKode());
        }
        if (baru.getAset() instanceof Laptop) {
            String idPeminjam = baru.getPeminjam().id();
            long aktif = daftar.stream()
                .filter(p -> p.getAset() instanceof Laptop)
                .filter(p -> p.getPeminjam().id().equals(idPeminjam))
                .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI
                          || p.getStatus() == StatusPeminjaman.DIPINJAM)
                .count();
            if (aktif >= kuotaLaptop) {
                throw new KuotaHabisException(idPeminjam, kuotaLaptop);
            }
        }
        daftar.add(baru);
    }
}