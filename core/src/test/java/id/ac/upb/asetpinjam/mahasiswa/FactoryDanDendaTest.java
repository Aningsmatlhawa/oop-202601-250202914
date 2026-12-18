package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;

@Tag("week10")
class FactoryDanDendaTest {

    @Test
    void ruangKapasitasNolDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ruangKapasitasNegatifDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void laptopSpesifikasiKosongDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", " ", "INV-1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void alatLabRisikoNullDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", new String[] {"Lab Fisika", null}))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMengisiKodeNamaDanJenis() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L-9", "Laptop Dosen", "i5/16GB", "INV-9");
        assertThat(a.getKode()).isEqualTo("L-9");
        assertThat(a.getNama()).isEqualTo("Laptop Dosen");
        assertThat(a.getJenis()).isEqualTo(JenisAset.LAPTOP);
    }

    @Test
    void factoryMenolakAtributKelebihan() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "80", "lebih"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void dendaProgresifNolHariHasilNol() {
        Aset a = new Ruang("R-1", "Aula", 10);
        assertThat(new LayananDenda(new DendaProgresif()).hitung(a, 0)).isZero();
    }

    @Test
    void dendaProgresifHariNegatifDitolak() {
        Aset a = new Ruang("R-1", "Aula", 10);
        LayananDenda layanan = new LayananDenda(new DendaProgresif());
        assertThatThrownBy(() -> layanan.hitung(a, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void strategiBisaDiganti() {
        Aset a = new Ruang("R-1", "Aula", 10);
        LayananDenda tetap = new LayananDenda((aset, hari) -> 100L);
        LayananDenda perHari = new LayananDenda((aset, hari) -> hari * 10L);
        assertThat(tetap.hitung(a, 5)).isEqualTo(100L);
        assertThat(perHari.hitung(a, 5)).isEqualTo(50L);
    }
}