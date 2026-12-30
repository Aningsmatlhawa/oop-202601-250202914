
package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    public AsetResponse buat(AsetRequest permintaan) {

        if (permintaan == null || permintaan.jenis() == null) {
            throw new IllegalArgumentException(
                    "Permintaan dan jenis aset tidak boleh null");
        }

        if (permintaan.kode() == null || permintaan.nama() == null) {
            throw new IllegalArgumentException(
                    "Kode dan nama tidak boleh null");
        }

        if (repository.cariByKode(permintaan.kode()).isPresent()) {
            throw new AsetSudahAdaException(permintaan.kode());
        }

        Aset aset = switch (permintaan.jenis()) {
            case RUANG -> AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.kapasitas() == null
                            ? null : permintaan.kapasitas().toString()
            );

            case LAPTOP -> AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
            );

            case ALAT_LAB -> AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
            );
        };

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
                .orElseThrow(
                        () -> new AsetTidakDitemukanException(kode));

        return AsetResponse.dari(aset);
    }

    public List<AsetResponse> semua() {
        return repository.semua()
                .stream()
                .map(AsetResponse::dari)
                .toList();
    }

    public void hapus(String kode) {
        boolean berhasil = repository.hapus(kode);

        if (!berhasil) {
            throw new AsetTidakDitemukanException(kode);
        }
    }
}
