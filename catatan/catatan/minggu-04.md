# Catatan Minggu 04: Polymorphism

Salin berkas ini menjadi `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya meng-override `hitungDenda(int)` di `Ruang`, `Laptop`, dan `AlatLab` dengan multiplier masing-masing (1x, 2x, 4x) dari tarif dasar varian saya. Saya juga mengisi dua overload `cari(...)` di `KatalogAset`: `cari(kata)` untuk pencarian nama tanpa membedakan huruf besar atau kecil, dan `cari(kata, jenis)` yang menambah syarat jenis aset. Tes `week4` saya jalankan sampai lulus.

## Keputusan desain
- Rumus denda (hari x multiplier x tarif, hari negatif ditolak) saya taruh di satu metode pembantu `Aset.dendaDasar(hari, multiplier)`. Tiap subclass tetap meng-override `hitungDenda` dan hanya memberi multiplier-nya, sehingga aturan hari negatif tidak disalin tiga kali.
- Hasil denda memakai `long`, dan perkalian diawali `(long) hari` agar tidak melimpah sebelum dikali tarif.
- Dua overload `cari` memakai satu metode privat `saring(kata, syarat)`. Overload pertama memakai syarat "semua lolos", overload kedua syarat "jenis sama", jadi logika pencocokan nama hanya ada di satu tempat.
- Pencarian memakai `toLowerCase(Locale.ROOT)` agar hasilnya tidak bergantung pada bahasa sistem komputer.
- `Aset.hitungDenda` di kelas dasar sengaja tidak berisi aturan denda. Metode itu akan dijadikan abstrak di minggu 5.

## Kendala
Panduan tidak mengatur apa yang terjadi bila `cari` dipanggil dengan `null`.

## Penggunaan AI
- Alat yang dipakai: Claude (Anthropic).
- Bagian yang dibantu AI: `hitungDenda` di tiga subclass, `Aset.dendaDasar`, serta `cari` dan `saring` di `KatalogAset`.
- Prompt utama:
  1. "Jelaskan materi minggu 4, apasaja yangg harus aku kerjakan di minggu ke 4"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
- Satu hal yang saya pahami lebih baik sekarang: Overriding dan overloading sama-sama polimorfisme, tetapi dipilih pada waktu berbeda. 
