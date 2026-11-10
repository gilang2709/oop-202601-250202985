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
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## A-01: rumus denda progresif
- Pertanyaan: Bagaimana denda dihitung agar makin lama terlambat makin berat, tetapi tidak pernah lebih murah dari denda flat?
- Keputusan: Tujuh hari pertama memakai tarif flat. Setiap hari setelah hari ke-7 dikenai tarif dua kali lipat. Rumusnya `flat(hari) + max(0, hari - 7) x flat(1 hari)`.
- Alasan: Seminggu pertama dianggap masa wajar sehingga tidak ada beda dengan flat. Setelah itu keterlambatan dianggap sudah mengganggu peminjam lain, jadi tarif naik. Rumusnya hanya memakai bilangan bulat sehingga tidak ada pembulatan. Syarat tes terpenuhi: 0 hari = 0, tidak pernah di bawah flat, tidak pernah turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Contoh Ruang dengan tarif Rp5.000: hari ke-7 sama (Rp35.000), hari ke-10 Rp65.000 (flat Rp50.000), hari ke-30 Rp265.000 (flat Rp150.000).
- Dampak ke kode: `DendaProgresif.hitung`, dengan konstanta `BATAS_HARI_NORMAL = 7`. Perkalian jenis aset tetap berasal dari `aset.hitungDenda(...)`, jadi multiplier 1x/2x/4x ikut berlaku.
- Tes yang membuktikan: [tambahkan tes sendiri di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/`, misalnya hari ke-7 sama dengan flat dan hari ke-8 lebih mahal dari flat]
 
