# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Pada minggu ini saya membuat REST API untuk mengelola data aset menggunakan Spring Boot. Saya membuat fitur untuk menambahkan aset, melihat semua aset, mencari aset berdasarkan kode, dan menghapus aset. Saya juga menghubungkan Controller dengan Service agar setiap permintaan bisa diproses dengan baik.

## Keputusan desain
Saya memisahkan bagian Controller dan Service supaya kode lebih rapi dan mudah dipahami. Controller bertugas menerima permintaan dari pengguna, sedangkan Service bertugas mengatur proses pengolahan data aset. Saya juga menggunakan AsetFactory untuk membantu membuat objek aset sesuai jenisnya.

## Kendala
Saya sempat mengalami kesulitan saat membuat dan menghubungkan bagian Controller dengan Service. Saya mengatasinya dengan memeriksa kembali kode dan mengikuti langkah pengerjaan satu per satu. Setelah selesai, saya menjalankan pengujian untuk memastikan fitur yang dibuat berjalan dengan benar.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** AsetController dan AsetService.
- **Prompt utama:**
  1. "Jelaskan tugas REST API minggu 12 dan apa saja yang harus dikerjakan."
  2. "Bantu saya membuat AsetController dan AsetService secara bertahap."
  3. "Jelaskan cara menjalankan pengujian REST API."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan kode dengan struktur project yang sudah tersedia agar sesuai dengan aturan tugas.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya jadi lebih paham cara kerja REST API, fungsi Controller dan Service, serta cara menghubungkan keduanya untuk mengelola data aset.

## Dokumentasi
![Tes minggu 12](Asset/Minggu12-1.png)
![Tes minggu 12](Asset/Minggu12-2.png)