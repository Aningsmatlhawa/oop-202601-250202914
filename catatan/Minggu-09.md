# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya mengubah 3 exception domain (PeminjamanBentrokException, KuotaHabisException, StatusTidakSahException) supaya konstruktornya menerima data dan pesannya jelas. Saya mengisi ubahStatus di Peminjaman dan ajukan di JadwalPeminjaman, lalu menyesuaikan bentrok, juga membuat KeputusanJadwalTest.

## Keputusan desain
Perpindahan status saya buat dengan tabel EnumMap berisi EnumSet, yang mengikuti aturan bisnis nomor 6. Status baru diisi setelah validasi lolos yang membuat status objek tidak berubah. Pemanggil wajib menyebut kode aset, id peminjam, kuota, status asl dan tujuan. Diajukan, pemeriksaan bentrok dan kuota selesai lebih dulu sebelum data ditambahkan sehingga jadwal tidak berubah. Saya memutuskan bahwa peminjaman Ditolak dan Dibatalkan tidak menempati jadwal dan Diajukan tidak dihitung kuota laptop.

## Kendala
Muncul error "Variable idPeminjam might not have been initialized" karena kunstruktor lama masih ada dan getId() tidak ditemukan peminjam karena peminjam adalah record sehingga getternya adalah id().

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: Tiga class exception, PeminjamanUbahStatus, JadwalPeminjamanBentrok dan ajukan.
- Prompt utama: -Bagaimana konsep pengerjaan minggu 09?
 -Kenapa error di getId? 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Mengganti getId() menjadi id() karena peminjam adalah record
- Satu hal yang saya pahami lebih baik sekarang: Validasi harus selesai sebelum status atau daftar diubah agar objek tetap konsisten.
