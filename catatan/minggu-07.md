# Catatan Minggu 07: Koleksi

## Yang saya kerjakan

Saya mengisi empat metode `JadwalPeminjaman`: `bentrok` (membandingkan rentang waktu pada aset yang sama), `semuaUrutMulai` (urut menaik dengan `Comparator`), `perAset` (pengelompokan menurut kode aset), dan `hapus` (berdasarkan id). Saya juga menulis dua keputusan di `docs/asumsi.md` (A-01 dan sebagian A-07) beserta delapan tes sendiri di `JadwalKeputusanTest` dan satu tes di `BatasBentrokTest`. Tes `week7` lulus.

## Keputusan desain

- **Batas bentrok (A-01):** rentang dianggap setengah terbuka. Peminjaman yang selesai tepat saat yang lain mulai tidak bentrok, karena pemakaian beruntun pada aset yang sama adalah hal wajar.
- **Status yang menempati jadwal (A-07):** DITOLAK dan DIBATALKAN tidak menempati jadwal, status lain tetap menempati.
- **Struktur data:** saya memakai satu `List<Peminjaman>` saja dan tidak menambah `Map` atau `Set`. Jumlah data kecil dan semua operasi mudah dilakukan dengan satu daftar yang urutannya sama dengan urutan penambahan. `perAset` dihitung saat dibutuhkan lewat `Collectors.groupingBy`, jadi tidak ada salinan data kedua yang harus dijaga tetap sinkron. Kekurangannya, `bentrok` dan `hapus` memeriksa daftar dari awal sehingga lambat bila datanya sangat banyak. Bila itu terjadi, `Map<String, List<Peminjaman>>` per kode aset akan mempercepat `bentrok`.
- `semuaUrutMulai` mengembalikan salinan yang sudah diurutkan, sehingga daftar asli dan urutan penambahannya tidak berubah. `perAset` memakai `LinkedHashMap` agar urutan kunci dan isi mengikuti urutan penambahan.

## Kendala

Saya ragu apakah 09:00-11:00 dan 11:00-13:00 bentrok, lalu memutuskan sendiri dan menulis alasannya di A-01.

## Penggunaan AI

- Alat yang dipakai: Claude (Anthropic).
- Bagian yang dibantu AI: `bentrok`, `semuaUrutMulai`, `perAset`, `hapus`, rancangan A-01 dan A-07, serta tes di `JadwalKeputusanTest` dan `BatasBentrokTest`.
- Prompt utama:
  Apasaja yang harus aku kerjakan di minggu 7.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang: Kenapa memilih `List` dan bukan `Map`, atau cara `Comparator.comparing` mengurutkan objek.