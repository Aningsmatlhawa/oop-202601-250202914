# Catatan Minggu 11: Persistensi Data (DAO dan JDBC)

## Yang saya kerjakan
Saya membuat `JdbcAsetDAO` dan `JdbcPeminjamanDAO` supaya aplikasi bisa menyimpan dan membaca data aset dan peminjaman dari PostgreSQL lewat JDBC. Database dijalankan dengan Docker Compose. Semua SQL hanya ada di kelas DAO, jadi logika bisnis tidak perlu tahu soal database. Hasilnya, `Minggu11DaoTest` (10 tes) lulus dan seluruh tes minggu 1 sampai 11 (92 tes) hijau.

## Keputusan desain
Saya pakai skema bawaan: semua jenis aset (Ruang, Laptop, AlatLab) disimpan di satu tabel `aset` dengan kolom pembeda `jenis`, dan kolom khusus tiap jenis diisi NULL kalau bukan jenisnya. Query jadi simpel tanpa JOIN, kekurangannya banyak kolom NULL. Semua query memakai `PreparedStatement`, resource ditutup dengan try-with-resources, dan `SQLException` dibungkus `DataAksesException`.

## Kendala
Tes awalnya hanya jalan untuk minggu 1 karena `minggu-aktif.txt` masih berisi `1`, jadi saya ubah jadi `11`. Script PowerShell sempat diblokir Windows, saya atasi dengan `Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass`. Sepuluh tes juga sempat error `UnsupportedOperationException: TODO` karena file DAO masih skeleton dan belum tertimpa kode saya; setelah diisi dan disimpan, semua lulus.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: `JdbcAsetDAO` dan `JdbcPeminjamanDAO`, plus setup Docker.
- Prompt utama: - "Cara memakai docker dari awal", - "Minggu 11 bagaimana konsepnya?", 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada
- Satu hal yang saya pahami lebih baik sekarang: file `.env` cuma dibaca Docker Compose, jadi variabel `DB_URL`, `DB_USER`, `DB_PASSWORD` harus diset sendiri di terminal supaya Java bisa konek, dan tes yang ter-skip itu bukan berarti lulus.