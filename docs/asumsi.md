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

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok. Rentang waktu diperlakukan setengah terbuka `[mulai, selesai)`: waktu mulai termasuk, waktu selesai tidak. Dua peminjaman bentrok bila `baru.mulai < ada.selesai` dan `ada.mulai < baru.selesai`.
- Alasan: Peminjaman beruntun pada aset yang sama (satu selesai, satu mulai) adalah pemakaian wajar, misalnya ruang kelas yang dipakai berurutan. Jika dianggap bentrok, setiap pergantian pemakai membutuhkan jeda yang tidak diminta aturan. Konsisten juga dengan validasi `Peminjaman` yang menuntut `selesai` setelah `mulai`, sehingga rentang tidak pernah berdurasi nol.
- Dampak ke kode: `JadwalPeminjaman.bentrok`, yang memakai `isBefore` pada kedua sisi (bukan `!isAfter`).
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulai`, `JadwalKeputusanTest.mulaiSamaDenganSelesaiTidakBentrok`, `JadwalKeputusanTest.rentangSamaPersisBentrok`, dan `JadwalKeputusanTest.tumpangTindihSatuMenitBentrok`.

## A-07: status yang menempati jadwal (bagian jadwal)
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal? (Pertanyaan kedua tentang kuota untuk status DIAJUKAN dilengkapi di minggu 9.)
- Keputusan: DITOLAK dan DIBATALKAN tidak menempati jadwal. Status lain (DIAJUKAN, DISETUJUI, DIPINJAM, TERLAMBAT, DIKEMBALIKAN) tetap menempati.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak akan terjadi, jadi menahan slotnya hanya membuat aset tampak penuh padahal kosong. DIAJUKAN tetap menempati supaya dua pengajuan tidak bisa berebut slot yang sama sebelum ada keputusan. DIKEMBALIKAN dibiarkan menempati karena sistem tidak menyimpan jam pengembalian sebenarnya, sehingga slot tidak bisa dibebaskan dengan aman.
- Dampak ke kode: `JadwalPeminjaman.bentrok` menyaring peminjaman lewat metode privat `menempatiJadwal`.
- Tes yang membuktikan: `JadwalKeputusanTest.peminjamanDitolakTidakMenempatiJadwal`, `JadwalKeputusanTest.peminjamanDibatalkanTidakMenempatiJadwal`, dan `JadwalKeputusanTest.peminjamanDisetujuiMenempatiJadwal`.

## Asumsi lain

## A-08: normalisasi kode aset
- Pertanyaan: Apakah kode aset dinormalisasi (trim, huruf besar) saat objek dibuat?
- Keputusan: Spasi di awal dan akhir kode dibuang (`trim`). Huruf besar/kecil tidak diubah.
- Alasan: Spasi tak sengaja (misalnya "A-01 " dari input atau salin-tempel) hampir pasti salah ketik, jadi aman dibuang. Mengubah ke huruf besar bisa menyamakan dua kode yang memang dimaksud berbeda, dan mengubah data yang sudah disimpan di database.
- Dampak ke kode: konstruktor `Aset` memanggil `wajibIsi(kode, "kode").trim()`.
- Tes yang membuktikan: `AsetNormalisasiTest.kodeDiTrimTapiHurufTidakDiubah`

## A-09: rumus denda progresif
- Pertanyaan: Bagaimana denda dihitung agar makin lama terlambat makin berat, tetapi tidak pernah lebih murah dari denda flat?
- Keputusan: Tujuh hari pertama memakai tarif flat. Setiap hari setelah hari ke-7 dikenai tarif dua kali lipat. Rumusnya `flat(hari) + max(0, hari - 7) x flat(1 hari)`.
- Alasan: Seminggu pertama dianggap masa wajar sehingga tidak ada beda dengan flat. Setelah itu keterlambatan dianggap sudah mengganggu peminjam lain, jadi tarif naik. Rumusnya hanya memakai bilangan bulat sehingga tidak ada pembulatan. Syarat tes terpenuhi: 0 hari = 0, tidak pernah di bawah flat, tidak pernah turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Contoh Ruang dengan tarif Rp5.000: hari ke-7 sama (Rp35.000), hari ke-10 Rp65.000 (flat Rp50.000), hari ke-30 Rp265.000 (flat Rp150.000).
- Dampak ke kode: `DendaProgresif.hitung`, dengan konstanta `BATAS_HARI_NORMAL = 7`. Perkalian jenis aset tetap berasal dari `aset.hitungDenda(...)`, jadi multiplier 1x/2x/4x ikut berlaku.
- Tes yang membuktikan: `DendaProgresifKeputusanTest.hariKeTujuhSamaDenganFlat`, `DendaProgresifKeputusanTest.hariKeDelapanLebihMahalDariFlat`, `DendaProgresifKeputusanTest.hariSetelahBatasDikenaiTarifGanda`, dan `DendaProgresifKeputusanTest.nolHariBerartiNolDenda`.