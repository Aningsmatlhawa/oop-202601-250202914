# Laporan Minggu 10: Design Pattern

1. **Tujuan dan ruang lingkup**: Saya membuat dua pola desain di aset pinjam, factory buat aset dan strategy hitung denda, juga menulis tes sendiri.
2. **Desain**: Strategy, LayananDenda tidak dibuat aturan denda sendiri, diberikan dari luar menggunakan konstruktor dan nilai null ditolak yang membuat DendaFlat dan DendaProgresif bisa bergantian tanpa menyentuh LayananDenda.
3. **Hasil**: 
![Tes minggu 10](Asset/HasilTestM-10.png) 82 Lulus, 0 Gagal

![Build minggu 10](Asset/BuildSuccesM-10.png)

4. **Keputusan dan asumsi**: Bentrok batas waktu (A-01) diuji di BatasBentrokTest: jam selesai yang sama dengan jam mulai tidak dianggap bentrok. Denda progresif (A-02) dibuat sebagai strategi DendaProgresif yang disuntikkan ke LayananDenda, jadi bisa diganti tanpa mengubah kelasnya. Peminjaman DITOLAK dan DIBATALKAN tidak menempati jadwal (A-03), dan DIAJUKAN tidak dihitung kuota laptop (A-04), keduanya diuji di KeputusanJadwalTest.
5. **Kendala dan solusi**: - PowerShell menolak menjalankan skrip uji mengatasinya dengan mengubah eksekusi di terminal. - Skrip uji tanpa hanya menjalankan tes minggu 1 jadi saya menambahkan angka 10 dibelakangnya agar tes uji bisa sampai minggu 10. - BatasBentrokTest tidak muncul dipengujian karna tidak ada tag @Tag("week7").
6. **Refleksi**: Saya akan memriksa daftar hasil setiap selesai menulis tes baru untuk memastikan tes tersebut berjaalan atau tidak agar cepat selesai dan tidak bolak balik. 