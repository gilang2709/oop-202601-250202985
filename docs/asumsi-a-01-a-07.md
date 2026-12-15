## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok. Rentang waktu diperlakukan setengah terbuka (mulai, selesai): waktu mulai termasuk, waktu selesai tidak. Dua peminjaman bentrok bila `baru.mulai < ada.selesai` dan `ada.mulai < baru.selesai`.
- Alasan: Peminjaman beruntun pada aset yang sama (satu selesai, satu mulai) adalah pemakaian wajar, misalnya ruang kelas yang dipakai berurutan. Jika dianggap bentrok, setiap pergantian pemakai membutuhkan jeda yang tidak diminta aturan. Konsisten juga dengan validasi `Peminjaman` yang menuntut `selesai` setelah `mulai`, sehingga rentang tidak pernah berdurasi nol.
- Dampak ke kode: `JadwalPeminjaman.bentrok`, yang memakai `isBefore` pada kedua sisi (bukan `!isAfter`).
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulai`, `JadwalKeputusanTest.mulaiSamaDenganSelesaiTidakBentrok`, `JadwalKeputusanTest.rentangSamaPersisBentrok`, dan `JadwalKeputusanTest.tumpangTindihSatuMenitBentrok`.

## A-07: status yang menempati jadwal (bagian jadwal)
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal? (Pertanyaan kedua tentang kuota untuk status DIAJUKAN dilengkapi di minggu 9.)
- Keputusan: DITOLAK dan DIBATALKAN tidak menempati jadwal. Status lain (DIAJUKAN, DISETUJUI, DIPINJAM, TERLAMBAT, DIKEMBALIKAN) tetap menempati.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak akan terjadi, jadi menahan slotnya hanya membuat aset tampak penuh padahal kosong. DIAJUKAN tetap menempati supaya dua pengajuan tidak bisa berebut slot yang sama sebelum ada keputusan. DIKEMBALIKAN dibiarkan menempati karena sistem tidak menyimpan jam pengembalian sebenarnya, sehingga slot tidak bisa dibebaskan dengan aman.
- Dampak ke kode: `JadwalPeminjaman.bentrok` menyaring peminjaman lewat metode privat `menempatiJadwal`.
- Tes yang membuktikan: `JadwalKeputusanTest.peminjamanDitolakTidakMenempatiJadwal`, `JadwalKeputusanTest.peminjamanDibatalkanTidakMenempatiJadwal`, dan `JadwalKeputusanTest.peminjamanDisetujuiMenempatiJadwal`.