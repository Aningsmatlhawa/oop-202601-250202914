# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok
- Alasan: Aset yang digunakan selesai jam 11.00 sudah ada, jadi peminjam berikutnya boleh langsung meminjam
- Dampak ke kode: `JadwalPeminjaman.bentrok` memakai `isBefore` pada kedua sisi, bukan `<=`.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok`,`mulaiSamaDenganSelesaiTidakBentrok`, `tigaPeminjamanBerturutanTidakBentrok`, `batasPasDiAsetBerbedaTidakBentrok`.

## Asumsi lain
## A-02: Rumus denda
- Pertanyaan: Bagaimana denda dihitung untuk keterlambatan?
- Keputusan: Denda progresif = denda flat + (15% x denda flat x jumlah hari terlambat). Jika terlambat 0 hari, denda 0. Hari negatif ditolak.
- Alasan: Denda sengaja naik makin cepat bila makin lama terlambat, supaya peminjam terdorong segera mengembalikan aset.
- Dampak ke kode: `DendaProgresif.hitung` (memakai `Aset.hitungDenda` sebagai denda flat) dan `LayananDenda`, yang menerima aturan denda lewat konstruktor.
- Tes yang membuktikan: `FactoryDanDendaTest.dendaProgresifRumusSesuai`, `dendaProgresifNolHariHasilNol`, `dendaProgresifHariNegatifDitolak`, `strategiBisaDiganti`.


## A-03: peminjaman DITOLAK/DIBATALKAN dan jadwal
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal?
- Keputusan: Tidak. Peminjaman DITOLAK dan DIBATALKAN tidak menempati jadwal. Status lain (DIAJUKAN, DISETUJUI, DIPINJAM, TERLAMBAT, DIKEMBALIKAN) tetap menempati jadwal.
- Alasan: Peminjaman yang ditolak atau dibatalkan sudah berakhir dan asetnya tidak terpakai, jadi slot waktunya harus bisa diajukan orang lain. DIAJUKAN tetap menempati jadwal supaya dua orang tidak bisa mengajukan slot yang sama sebelum ada keputusan.
- Dampak ke kode: `JadwalPeminjaman.bentrok` memanggil `menempatiJadwal`, yang mengecualikan status DITOLAK dan DIBATALKAN. `ajukan` memakai `bentrok`, jadi ikut berubah.
- Tes yang membuktikan: `KeputusanJadwalTest.ditolakTidakMenempatiJadwal`, `dibatalkanTidakMenempatiJadwal`, `diajukanMasihMenempatiJadwal`.

## A-04: status yang dihitung dalam kuota laptop
- Pertanyaan: Apakah peminjaman berstatus DIAJUKAN dihitung dalam kuota laptop?
- Keputusan: Tidak. Hanya DISETUJUI dan DIPINJAM yang dihitung, dan hanya untuk aset berjenis laptop milik peminjam yang sama.
- Alasan: Aturan bisnis nomor 5 menyebut hanya status DISETUJUI atau DIPINJAM. Pengajuan juga belum tentu disetujui, jadi tidak adil kalau sudah memotong kuota peminjam.
- Dampak ke kode: `JadwalPeminjaman.ajukan` menghitung peminjaman laptop milik peminjam yang sama dengan status DISETUJUI atau DIPINJAM, lalu melempar `KuotaHabisException` jika jumlahnya sudah mencapai `kuotaLaptop`.
- Tes yang membuktikan: `KeputusanJadwalTest.diajukanTidakDihitungKuota`, `disetujuiDihitungKuota`.

## A-05: pembagian validasi di AsetFactory
- Pertanyaan: Siapa yang memeriksa isi atribut aset, factory atau konstruktor kelasnya?
- Keputusan: Factory hanya memeriksa jenis tidak null, jumlah atribut, dan format angka atau nama enum. Validasi isi (kapasitas lebih dari 0, spesifikasi tidak kosong) dikerjakan konstruktor Ruang, Laptop, dan AlatLab.
- Alasan: Aturan yang sama tidak ditulis di dua tempat, jadi tidak bisa saling bertentangan.
- Dampak ke kode: `AsetFactory.buat` dan konstruktor `Ruang`, `Laptop`, `AlatLab`.
- Tes yang membuktikan: `FactoryDanDendaTest.ruangKapasitasNolDitolak`, `laptopSpesifikasiKosongDitolak`, `factoryMenolakAtributKelebihan`.

## A-06: pemetaan hierarki aset ke tabel 
- Pertanyaan: Bagaimana hierarki Aset (Ruang, Laptop, AlatLab) dipetakan ke database?
- Keputusan: Pakai skema bawaan: satu tabel `aset` dengan kolom pembeda `jenis`. Kolom khusus subkelas diisi NULL bila bukan jenisnya.
- Alasan: Hierarkinya kecil, jadi satu tabel membuat query sederhana tanpa JOIN. Kekurangannya banyak kolom NULL, tapi aturan per jenis sudah dijaga konstruktor kelas.
- Dampak ke kode: `JdbcAsetDAO.isi` dan `JdbcAsetDAO.dariBaris` (objek dibuat lewat `AsetFactory`).
- Tes yang membuktikan: `Minggu11DaoTest.simpanLaluCariRuang`, `simpanLaluCariLaptop`, `semuaMengembalikanSemuaAset`.