# Laporan Singkat Minggu 6: UML dan SOLID

## 1. Tujuan dan ruang lingkup

Memodelkan sistem Aset-Pinjam dengan Class Diagram dan Sequence Diagram, lalu menunjukkan dua prinsip SOLID di kode. Cakupannya kode yang sudah ada sampai minggu 5, dengan tanda tangan metode minggu 7 sampai 11 yang masih TODO.

## 2. Desain

- **Class diagram** dibagi tiga supaya terbaca: model dengan kontrak, jadwal, dan katalog; denda, factory, dan DAO; serta hierarki exception. Setiap diagram menampilkan atribut dan method dengan tipe dan visibility, relasi dengan multiplicity, dan nama paket.
- **Sequence diagram** menggambarkan `ajukan(baru)` dengan fragmen `alt` bersarang: bentrok melempar `PeminjamanBentrokException`, kuota laptop habis melempar `KuotaHabisException`, dan jalur sukses memanggil `tambah(baru)`.
- **SOLID:** Open/Closed (`Aset` dengan subclass dan `AturanDenda`) dan Dependency Inversion (`JdbcPeminjamanDAO` dan `LayananDenda`).

## 3. Hasil

- Berkas di `docs/uml/`: `class-diagram`, `class-layanan`, `class-exception`, `sequence-pengajuan` (masing-masing `.puml`, `.png`, `.svg`) dan `solid.md`.
- Tes `Minggu06DokumenTest` (3 tes): ![Tes minggu 6 hijau](image/minggu-06-tes-hijau.png)
- Tautan commit: https://github.com/gilang2709/oop-202601-250202985/commit/921f4f9 . Repositori: https://github.com/gilang2709/oop-202601-250202985

## 4. Keputusan dan asumsi

Diagram mengikuti kode saat ini, bukan rancangan ideal, dan metode yang belum diisi diberi catatan minggu pengisiannya. Pilihan prinsip SOLID dan alasannya ada di `docs/uml/solid.md`.

## 5. Kendala dan solusi

Kendala yang saya alami adalah masih bingung saat memilih relasi pada diagram dan menyesuaikan diagram dengan kode. Contohnya, saya ragu apakah hubungan `JadwalPeminjaman` ke `Peminjaman` termasuk aggregation, composition, atau association biasa. Saya mengatasinya dengan bertanya ke AI (Claude), lalu membandingkan penjelasannya dengan class diagram dan kode di repo saya.

## 6. Refleksi

Kalau mengulang, saya akan mencoba menggambar class diagram dan menentukan relasinya sendiri lebih dulu dari kode, baru membandingkannya dengan penjelasan AI. Dengan begitu saya paham alasan setiap relasi, termasuk beda aggregation dan composition, dan tidak hanya menerima hasil jadi.