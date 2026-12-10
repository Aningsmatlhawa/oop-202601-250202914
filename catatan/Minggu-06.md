# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Saya membuat class diagram dari gabungan kode di core, Sequence diagram pengajuan peminjaman, dan solid.md yang menjelaskan dua prinsip SOLID. Saya membuat diagram di draw.io.

## Keputusan desain
Dengan prinsip solid yang dipilih yaitu OCP pada aset dan subclass-nya (ruang, laptop, alatlab), dan ISP pada DapatDipinjam. Sequence diagram skenario kedua memakai kondisi bisaDipinjam() = false sebagai penolakan.

## Kendala
Saya memilih tidak bentrok karna tidak ada kode yang menyebutkan bentrok, jadi saya memakai aset tidak bisa dipinjam sebagai ganti dan saat menjalankan tes lokal menggunakan PowerShell memblokir skrip dan mvn tidak dikenal, sehingga perlu memasukan ulang mvn.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: Puml Class Diagram dan Sequence Diagram
- Prompt utama: - "Tidak ada kode yang bilang jika bentrok, jadi saya menggunakan kode tidak bentrok saja", -Puml diagram yang bener dan sesuai seperti ini atau ini?"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak menambahkan DIP ke solid.md agar tidak salah
- Satu hal yang saya pahami lebih baik sekarang: hitungDenda dibuat abstract di Aset. saya bisa menambahkan jenis aset baru tanpa mengubah Aset disebut OCP.
