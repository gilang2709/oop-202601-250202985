# Catatan Minggu 05: Abstraction

Salin berkas ini menjadi `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya mengisi `bisaDipinjam()` di `Aset`, lalu menjadikan `Aset` kelas `abstract` bersama `hitungDenda` dan `getJenis` yang kini abstrak. Saya juga menulis dua implementasi `AturanDenda`: `DendaFlat` yang memakai `aset.hitungDenda(hari)`, dan `DendaProgresif` dengan rumus sendiri yang dicatat di `docs/asumsi.md` (A-09). Tes `week5` saya jalankan sampai lulus, dan tes minggu 2 sampai 4 tetap lulus.

## Keputusan desain
- `Aset` memakai **abstract class** karena menyimpan data dan perilaku bersama (kode, nama, status, kondisi, dan `bisaDipinjam`) yang diwariskan ke semua jenis. `AturanDenda` memakai **interface** karena hanya mendefinisikan kontrak "cara menghitung denda" yang bisa dipenuhi kelas mana pun tanpa hubungan pewarisan.
- `getJenis()` juga saya jadikan abstrak, bukan hanya `hitungDenda`. Panduan hanya menyebut `hitungDenda`, tetapi `Aset` tidak punya jawaban yang masuk akal untuk jenisnya sendiri, dan semua subclass sudah meng-override-nya.
- `DendaFlat` dan `DendaProgresif` tidak mengulang rumus multiplier. Keduanya memanggil `aset.hitungDenda(...)`, sehingga aturan 1x, 2x, dan 4x tetap hanya ada di satu tempat (subclass `Aset`).
- Rumus progresif: tujuh hari pertama flat, setelah itu tarif dua kali lipat. Alasan lengkap dan contoh angka ada di A-09.

## Kendala
Kendala utama adalah merancang rumus `DendaProgresif` yang harus memenuhi empat syarat sekaligus: 0 hari bernilai 0, tidak pernah lebih murah dari flat, tidak pernah turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Saya mengatasinya dengan membuat denda progresif sebagai flat ditambah tarif tambahan untuk hari setelah hari ke-7, sehingga tiga syarat pertama otomatis terpenuhi

## Penggunaan AI
- Alat yang dipakai: Claude (Anthropic).
- Bagian yang dibantu AI: `Aset.bisaDipinjam` dan perubahan menjadi abstrak, `DendaFlat`, `DendaProgresif`, serta rancangan entri A-09.
- Prompt utama: apasaja yang harus aku kerjakan di minggu 5
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
- Satu hal yang saya pahami lebih baik sekarang: Saya memakai abstract class untuk `Aset` karena semua jenis aset berbagi data dan perilaku yang sama. Saya memakai interface untuk `AturanDenda` karena ia hanya mendefinisikan satu kontrak, dan kelas mana pun bisa memenuhinya. Karena itu `DendaFlat` dan `DendaProgresif` bisa saling menggantikan tanpa mengubah kode pemanggil.
