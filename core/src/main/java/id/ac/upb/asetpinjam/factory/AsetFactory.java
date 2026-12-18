package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Atribut tidak boleh null");
        }
        return switch (jenis) {
            case RUANG -> {
                wajibJumlah(jenis, atribut, 1);
                yield new Ruang(kode, nama, ubahKeAngka(atribut[0], "kapasitas"));
            }
            case LAPTOP -> {
                wajibJumlah(jenis, atribut, 2);
                yield new Laptop(kode, nama, atribut[0], atribut[1]);
            }
            case ALAT_LAB -> {
                wajibJumlah(jenis, atribut, 2);
                yield new AlatLab(kode, nama, atribut[0], ubahKeRisiko(atribut[1]));
            }
        };
    }

    private static void wajibJumlah(JenisAset jenis, String[] atribut, int jumlah) {
        if (atribut.length != jumlah) {
            throw new IllegalArgumentException(
                    jenis + " membutuhkan " + jumlah + " atribut, tetapi diberi " + atribut.length);
        }
    }

    private static int ubahKeAngka(String nilai, String namaField) {
        if (nilai == null) {
            throw new IllegalArgumentException(namaField + " tidak boleh null");
        }
        try {
            return Integer.parseInt(nilai.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(namaField + " harus berupa angka: " + nilai, e);
        }
    }

    private static TingkatRisiko ubahKeRisiko(String nilai) {
        if (nilai == null) {
            throw new IllegalArgumentException("Tingkat risiko tidak boleh null");
        }
        try {
            return TingkatRisiko.valueOf(nilai.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tingkat risiko tidak dikenal: " + nilai, e);
        }
    }
}