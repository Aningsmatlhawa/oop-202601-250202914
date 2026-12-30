
package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Badan permintaan untuk membuat aset.
 * RUANG: kapasitas;
 * LAPTOP: spesifikasi, nomorInventaris;
 * ALAT_LAB: laboratorium, tingkatRisiko.
 */
public record AsetRequest(
        @NotNull(message = "Jenis aset wajib diisi")
        JenisAset jenis,

        @NotBlank(message = "Kode tidak boleh kosong")
        String kode,

        @NotBlank(message = "Nama tidak boleh kosong")
        String nama,

        Integer kapasitas,
        String spesifikasi,
        String nomorInventaris,
        String laboratorium,
        String tingkatRisiko) {
}
