package id.ac.upb.asetpinjam.exception;

/** Minggu 9: kuota peminjaman peminjam sudah habis. Pesan menyebut peminjam dan kuotanya. */
public class KuotaHabisException extends AsetPinjamException {

    private final String idPeminjam;
    private final int kuota;

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota laptop habis untuk peminjam " + idPeminjam + " (kuota maksimum: " + kuota + ")");
        this.idPeminjam = idPeminjam;
        this.kuota = kuota;
    }

    public String getIdPeminjam() {
        return idPeminjam;
    }

    public int getKuota() {
        return kuota;
    }
}