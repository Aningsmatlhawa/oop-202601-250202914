# SOLID
Dua prinsip yang saya pilih: OCP dan ISP.

## - OCP (Open/Closed)
Kelas yang terlibat: Aset, Ruang, Laptop, AlatLab.
Aset punya method abstract hitungDenda. Tiap subclass menghitung dendanya sendiri. Ruang memakai hariTerlambat * dendaPerHari, Laptop dikali 2, dan AlatLab dikali 4.
Jadi kode yang memakai Aset tinggal memanggil hitungDenda tanpa perlu mengecek jenisnya dulu. Kalau nanti ada jenis aset baru, saya cukup membuat subclass baru tanpa mengubah Aset. Itu yang dimaksud terbuka untuk ditambah tapi tidak perlu diubah.
Ketiga subclass juga sama-sama melempar IllegalArgumentException kalau hariTerlambat negatif, jadi bisa saling menggantikan sebagai Aset (LSP).

## -ISP (Interface Segregation)
Kelas yang terlibat: DapatDipinjam dan Aset.
DapatDipinjam hanya punya satu method, yaitu bisaDipinjam(). Bagian kode yang hanya perlu tahu apakah sesuatu boleh dipinjam cukup memakai interface ini. Ia tidak perlu tahu method lain di Aset seperti hitungDenda atau getKode. Interface yang kecil membuat ketergantungannya lebih sempit.
Yang masih kurang dari kesimpulan ini:
Ruang, Laptop, dan AlatLab memanggil Varian.aktif() langsung di hitungDenda. Berarti ketiganya bergantung pada kelas konkret, bukan pada abstraksi, dan itu tidak sesuai prinsip DIP. Varian dari dosen, jadi saya tidak mengubahnya.