# Catatan Minggu 03: Inheritance

## Yang saya kerjakan
Saya membuat class latLab yang mewarisi class Aset menggunakn keyword extend dan menambahkan atribut laboratorium dan tingkatRisiko dan membuat constructor, geter untuk mengambil nilai, menambah validasi agar laboratorium tidak kosong dan risiko tidak null. 

## Keputusan desain
Saya menggunakan inheritance agar class AlatLab menggunakan atribut dan method yang sudah ada di class Aset laboratorium dan tingkatRisiko dibuat private agar nilainya diatur lewat constructor
## Kendala
Saat menulis IllegalArgumentException dan muncul error sepert unreachable statement dan duplicate method. Diatasi dengan mengecek method yang terduplikat dan memperbaiki bagian TODO 

## Penggunaan AI
- Alat yang dipakai: GPT
- Bagian yang dibantu AI: Class AlatLab, constructor, validasi, dan getter.
- Prompt utama: "kenapa bagian throw selalu merah?", "Selalu muncul error dibagian IllegalArgumentException"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
Menyesuaikan kembali kode berdasarkan struktur project dan intruksi tugasagar tidak mengubah bagian lain.
- Satu hal yang saya pahami lebih baik sekarang:
 Cara kerja inheritance menggunakan extends, super() untuk memanggil constructor class induk, dan lebih teliti dalam menulis kode.