# Catatan Minggu 13: Validasi dan Laporan REST API

## Yang saya kerjakan
Pada minggu ini saya mengerjakan validasi data aset agar data yang dimasukkan tidak boleh kosong. Saya juga membuat penanganan error supaya pesan kesalahan dari API lebih jelas. Selain itu, saya membuat laporan untuk menghitung jumlah aset berdasarkan jenisnya.

## Keputusan desain
Saya menggunakan @NotNull dan @NotBlank untuk mengecek data yang wajib diisi. Saya juga membuat GlobalExceptionHandler supaya kesalahan bisa ditangani dalam satu tempat. Untuk menghitung jumlah aset, saya menggunakan Stream API agar data lebih mudah dikelompokkan berdasarkan jenisnya.

## Kendala
Saya sempat bingung saat mencari file GlobalExceptionHandler yang benar karena ada file dengan nama yang sama di folder berbeda. Setelah memeriksa kembali lokasi dan package-nya, saya berhasil menemukan file yang tepat dan memperbaikinya. Setelah itu, saya menjalankan pengujian ulang dan hasilnya berhasil.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** AsetRequest, GlobalExceptionHandler, AsetController, dan LaporanController.
- **Prompt utama:**
  1. "Bantu saya mengerjakan tugas REST API minggu 12 dan 13 secara bertahap."
  2. "Bantu perbaiki kode GlobalExceptionHandler yang masih error."
  3. "Jelaskan cara membuat validasi dan laporan aset."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan kode yang diberikan dengan susunan folder dan file di project saya supaya tidak terjadi kesalahan.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya jadi lebih paham cara mengecek data yang masuk, menangani error pada API, dan menghitung jumlah aset berdasarkan jenisnya.
## Dokumentasi
