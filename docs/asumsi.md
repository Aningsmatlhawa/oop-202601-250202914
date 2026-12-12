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
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMuaiTidakBentrok`,`mulaiSamaDenganSelesaiTidakBentrok`, `tigaPeminjamanBerturutanTidakBentrok`, `batasPasDiAsetBerbedaTidakBentrok`.

## Asumsi lain
## A-02: Rumus denda 
- Pertanyaan: Bagaimana denda dihitung untuk keterlambatan?
- Keputusan: denda progresif sebesar 15% dari total denda flat untuk setiap hari keterlambatan. jika terlambat 0 hari, denda 0.
- Alasan: dendanya jadi lebih besar kalau makin lama terlambat yang membuat rumus semakin mudah dihitung.
- Dampak ke kode: `Aset.hitungDenda(int hariTerlambat)`, dan `DendaProgresif`.


