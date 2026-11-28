# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
Yang saya kerjakan adalah mengubah class Aset menjadi abstract class dan membuat method hitungDenda() serta get jenis() menjadi abstract. Juga mengisi method bisaDipinjam() berdasarkan status dan kondisi aset.

## Keputusan desain
Saya menggunakan denda progresif sebesarr 15% dari total denda flat untuk setiap hari keterlambatan. Jika keterlambatan 0 hari, maka dendanya 0.

## Kendala
Saat menulis Illegal terdapat error dicodenya, saya mengubah semua code. Dan mengalami saat menjalankan tes karena PowerShell memblokir script.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Aset.java, DendaProgresif.java
- Prompt utama: - Menanyakan minggu ke 5 disuruh bagaimana, - Cara mengubah class Aset menjadi abstract, - Perhtungan DendaProgresif.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: -
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih memahami pengunaan abstract class dan interface dan aturan denda flat dan progresif dapat diterapkan dicara yang berbeda. 
