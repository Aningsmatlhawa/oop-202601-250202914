package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DIBATALKAN;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DISETUJUI;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DITOLAK;

/** Tes keputusan mahasiswa minggu 9 (lihat docs/asumsi.md). */
@Tag("week9")
class KeputusanJadwalTest {

    private JadwalPeminjaman jadwalDenganR1(int mulai, int selesai) {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        jadwal.tambah(TestSupport.pinjam("lama", TestSupport.peminjam("P1"),
                TestSupport.ruang("R-1"), mulai, selesai));
        return jadwal;
    }

    @Test
    void ditolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman lama = TestSupport.pinjam("lama", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        jadwal.tambah(lama);
        lama.ubahStatus(DITOLAK);
        assertThatCode(() -> jadwal.ajukan(
                TestSupport.pinjam("baru", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12)))
                .doesNotThrowAnyException();
    }

    @Test
    void dibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman lama = TestSupport.pinjam("lama", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        jadwal.tambah(lama);
        lama.ubahStatus(DISETUJUI);
        lama.ubahStatus(DIBATALKAN);
        assertThatCode(() -> jadwal.ajukan(
                TestSupport.pinjam("baru", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12)))
                .doesNotThrowAnyException();
    }

    @Test
    void diajukanMasihMenempatiJadwal() {
        JadwalPeminjaman jadwal = jadwalDenganR1(9, 11); // status DIAJUKAN
        assertThatThrownBy(() -> jadwal.ajukan(
                TestSupport.pinjam("baru", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12)))
                .isInstanceOf(PeminjamanBentrokException.class);
    }

    @Test
    void batasWaktuBersentuhanTidakBentrok() {
        JadwalPeminjaman jadwal = jadwalDenganR1(9, 11);
        assertThatCode(() -> jadwal.ajukan(
                TestSupport.pinjam("baru", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 11, 13)))
                .doesNotThrowAnyException();
    }

    @Test
    void diajukanTidakDihitungKuota() {
        int kuota = Varian.aktif().kuotaLaptop;
        JadwalPeminjaman jadwal = new JadwalPeminjaman(kuota);
        Peminjam budi = TestSupport.peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            // status default DIAJUKAN, tidak dinaikkan ke DISETUJUI
            jadwal.tambah(TestSupport.pinjam("k" + i, budi, TestSupport.laptop("L-" + i), 8, 9));
        }
        assertThatCode(() -> jadwal.ajukan(
                TestSupport.pinjam("lagi", budi, TestSupport.laptop("L-LAGI"), 8, 9)))
                .doesNotThrowAnyException();
    }

    @Test
    void disetujuiDihitungKuota() {
        int kuota = Varian.aktif().kuotaLaptop;
        JadwalPeminjaman jadwal = new JadwalPeminjaman(kuota);
        Peminjam budi = TestSupport.peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            Peminjaman p = TestSupport.pinjam("k" + i, budi, TestSupport.laptop("L-" + i), 8, 9);
            p.ubahStatus(DISETUJUI);
            jadwal.tambah(p);
        }
        assertThatThrownBy(() -> jadwal.ajukan(
                TestSupport.pinjam("lagi", budi, TestSupport.laptop("L-LAGI"), 8, 9)))
                .isInstanceOf(KuotaHabisException.class);
    }
}