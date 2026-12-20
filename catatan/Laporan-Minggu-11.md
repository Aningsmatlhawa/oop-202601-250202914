# Laporan Singkat Minggu 11

1. **Tujuan dan ruang lingkup**: Mengimplementasikan lapisan akses data untuk Aset-Pinjam seperti `JdbcAsetDAO`, dan `JdbcPeminjamanDAO. Kedua menyimpan dan membaca data dari PostgreSQL yang dijalankan Docker menggunakan Jdbc segingga  logika bisnis tidak perlu ada SQL.
2. **Desain**: - Semua SQL cuma ada di `JdbcAsetDAO` dan `JdbcPeminjamanDAO` (implementasi `AsetDAO` dan `PeminjamanDAO` dari dosen).
- Koneksi dikirim lewat konstruktor (`Supplier<Connection>`).
- Semua query pakai `PreparedStatement` dengan `?`, aman dari SQL injection.
- try-with-resources menutup resource otomatis; `SQLException` dibungkus `DataAksesException`.
- Aset dibuat lewat `AsetFactory`; peminjaman memanggil `AsetDAO.cariByKode`, jadi tidak ada pembuatan ganda.
3. **Hasil**:
![Tes minggu 11](Asset/HasilTest-M11.png) 10 tes DAO lulus, 92 `Build Succes`.
4. **Keputusan dan asumsi**: Saya pakai skema bawaan, jadi semua jenis aset (Ruang, Laptop, AlatLab) disimpan di satu tabel `aset` dan dibedakan lewat kolom `jenis`. Kolom khusus tiap jenis diisi NULL kalau bukan jenisnya. Kelebihannya query simpel tanpa JOIN, kekurangannya banyak kolom NULL.
5. **Kendala dan solusi**:
Awalnya tes cuma jalan untuk minggu 1 karena `minggu-aktif.txt` masih berisi `1`, jadi saya ubah jadi `11`. Script PowerShell juga sempat diblokir Windows, saya atasi dengan `Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass`. 10 tes minggu 11 sempat error `UnsupportedOperationException: TODO` karena file DAO masih skeleton dan belum tertimpa kode saya; setelah diisi dan disimpan, semua tes lulus.
6. **Refleksi**: 
Kalau mengulang, saya akan mengganti cara membuka koneksi. Sekarang tiap method membuka dan menutup `Connection` baru, sederhana tapi boros kalau dipanggil sering. Mengecek kode satu-satu agar tidak error saat di run.