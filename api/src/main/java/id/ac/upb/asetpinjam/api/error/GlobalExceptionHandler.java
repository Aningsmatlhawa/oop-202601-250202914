
package id.ac.upb.asetpinjam.api.error;

import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<Map<String, Object>> buatRespons(
            HttpStatus status, String pesan,
            Map<String, String> kesalahan) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status.value());
        body.put("pesan", pesan);
        body.put("kesalahan", kesalahan);

        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tanganiValidasiField(
            MethodArgumentNotValidException ex) {

        Map<String, String> kesalahan = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                kesalahan.put(error.getField(), error.getDefaultMessage())
        );

        return buatRespons(
                HttpStatus.BAD_REQUEST,
                "Validasi gagal",
                kesalahan
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> tanganiValidasi(
            IllegalArgumentException ex) {

        return buatRespons(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                Map.of()
        );
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<Map<String, Object>> tanganiDuplikat(
            AsetSudahAdaException ex) {

        return buatRespons(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                Map.of()
        );
    }

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<Map<String, Object>> tanganiTidakDitemukan(
            AsetTidakDitemukanException ex) {

        return buatRespons(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                Map.of()
        );
    }
}
