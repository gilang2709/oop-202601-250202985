# Catatan Minggu 06: UML dan SOLID

Salin berkas ini menjadi `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya membuat tiga class diagram dari kode yang sudah ada (model, jadwal, dan katalog; denda, factory, dan akses data; hierarki exception), satu sequence diagram pengajuan peminjaman dengan fragmen `alt`, dan `docs/uml/solid.md` tentang prinsip Open/Closed dan Dependency Inversion. Sumber diagram berupa berkas PlantUML (`.puml`), dan gambarnya saya render ke `.png` dan `.svg`. Tes `week6` hanya memeriksa berkas ada, jadi isinya saya cocokkan dengan kode secara terpisah.

## Keputusan desain
- Diagram mengikuti kode saat ini, bukan rancangan ideal. Metode yang masih TODO (`bentrok`, `ajukan`, `ubahStatus`) tetap digambar dengan tanda tangan aslinya dan diberi catatan minggu pengisiannya.
- `LayananDenda` hanya digambar sebagai dependensi pada `AturanDenda`, karena field `aturan` baru ditambahkan di minggu 10.
- `JadwalPeminjaman` dan `KatalogAset` saya gambar sebagai aggregation (belah ketupat kosong) ke `Peminjaman` dan `Aset`, karena objek yang disimpan tetap bisa hidup di luar daftar itu. `Peminjaman` ke `Peminjam` dan `Aset` saya gambar sebagai association biasa karena tidak ada yang memiliki yang lain.
- Pada sequence diagram, urutan pemeriksaan (bentrok dulu, baru kuota laptop) saya ambil dari Javadoc `JadwalPeminjaman.ajukan`.
- Prinsip SOLID yang saya tunjukkan: Open/Closed pada `Aset` dan subclass-nya serta `AturanDenda`, dan Dependency Inversion pada `JdbcPeminjamanDAO` dan `LayananDenda`. Alasan lengkap ada di `docs/uml/solid.md`.

## Kendala
Kendala yang saya alami adalah masih bingung saat memilih alat gambar, memilih relasi, dan menyesuaikan diagram dengan kode.

## Penggunaan AI
- Alat yang dipakai: Claude (Anthropic).
- Bagian yang dibantu AI: berkas `class-diagram.puml`, `class-layanan.puml`, `class-exception.puml`, `sequence-pengajuan.puml`, dan `solid.md`.
- Prompt utama: Apasaja yang harus aku kerjakan di minggu 6, jelaskan.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang: perbedaan aggregation dan composition
