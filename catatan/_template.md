# Catatan Minggu 07: Koleksi

Salin berkas ini menjadi `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya mengisi method bentrok, semua UrutMulai, perAset, dan hapus di JadwalPeminjaman. 
## Keputusan desain
Selesai dengan pinjam dianggap tidak bentrok, sehingga kondisi yang saya pakai isBefore dan bukan<=, saya memakai struktur data List karena data ditelusuri dan diurutkan, dan untuk hasil perAset menggunakan Map karena dikelompokkan, serta tidak memakai set.

## Kendala
PowerShell memblokir skrip dan mvn tidak dikenal, lalu saya memasan Maven secara manual dan mendaftarkan di PATH.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: method bentrok, semuaUrutMulai, perAset, dan hapus di JadwalPeminjaman.java, dan BatasBentrokTest.java
- Prompt utama: -Tolong berikan penjelasan konsep tugas w7, -Menginstall mvn dari awal, -Pengubahan kode 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: mengubah kode di  getId() dan menambahkan import Comparator di atas.
- Satu hal yang saya pahami lebih baik sekarang: jika memakai isBefore, jam selesai tidak ikut dihitung, jadi jam peminjaman ada jeda dan tidak bentrok, tetapi jika pakai <= semuanya menjadi bentrok karena dianggap sama.
