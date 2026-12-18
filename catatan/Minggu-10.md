# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Mengisi AsetFactory. agar Ruang, Laptop, dan AlatLab lewat satu jalan dan mengisi LayananDenda supaya aturan denda diberikan dari luar  lewat konstruktor, juga menulis FactoryDanDendaTest berisi 9 tes dan menambahkan BatasBentrkTest agar berjalan dengan hasil akhir 82 lulus, 0 gagal.

## Keputusan desain
AsetFactory hanya memeriksa jumlah atribut dan format angka, lalu isi kapasitas lebih dari nol diberikan ke konstruktor Ruang dan Laptop agar tidak double. LayananDenda menolak null dan menyimpan di field final.

## Kendala
Skrip uji.ps1 diblokir PowerShell lalu saya mengubah kebijakan eksekusi untuk sesi terminal. Skrip tanpa angka hanya menjalankan minggu 1, sehingga saya enambahkan angka 10 agar sampai di pengujian minggu 1. Lupa menambahkan tag week 7 di BatasBentrokTest, jadi saya menambahkan @tag("week7").

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: AsetFactory.java, Konstruktor di LayananDenda, BatasBentrokTest.java
- Prompt utama: "Minggu 1 alurnya bagaimana?", "Kenapa bentroktes tidak berjalan dipengujian?"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Menambahkan tag week 7 agar pengujian BatasBentrokTest.java bisa dijalankan .
- Satu hal yang saya pahami lebih baik sekarang: aturan denda lebih baik disuntikkan lewat konstruktor daripada dibuat dalam LayananDenda.