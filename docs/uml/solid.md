# Prinsip SOLID di kode Aset-Pinjam

Dua prinsip yang saya tunjukkan adalah Open/Closed (OCP) dan Dependency Inversion (DIP). Keduanya sudah terlihat di kode minggu 1 sampai 5 tanpa refactor tambahan.

## 1. Open/Closed Principle: `Aset`, `Ruang`, `Laptop`, `AlatLab`, dan `AturanDenda`

Kelas terbuka untuk ditambah dan tertutup untuk diubah. `Aset` mendeklarasikan `hitungDenda(int)` sebagai metode abstrak, dan `Ruang` (1x), `Laptop` (2x), serta `AlatLab` (4x) masing-masing mengisinya sendiri. Kode yang memakai denda, seperti `DendaFlat.hitung` dan `DendaProgresif.hitung`, hanya memanggil `aset.hitungDenda(...)` dan tidak pernah memeriksa jenis aset dengan `instanceof` atau `switch`.

Bila nanti ada jenis baru, misalnya `Sensor` dengan faktor 6, saya cukup menulis satu subclass baru. `Aset`, `DendaFlat`, `DendaProgresif`, dan `KatalogAset` tidak perlu disentuh. Hal yang sama berlaku untuk interface `AturanDenda`: aturan denda baru berarti kelas baru yang mengimplementasikannya, bukan mengedit aturan yang sudah berjalan dan sudah dites.

Batasnya: `AsetFactory.buat` (minggu 10) menerima `JenisAset` dan hampir pasti memilih kelas lewat percabangan. Di titik itu penambahan jenis baru tetap menuntut satu perubahan, jadi OCP di sana hanya terpenuhi sebagian.

## 2. Dependency Inversion Principle: `JdbcPeminjamanDAO`, `AsetDAO`, dan `LayananDenda`

Kelas tingkat atas bergantung pada abstraksi, bukan pada kelas konkret. `JdbcPeminjamanDAO` menerima `AsetDAO` (interface) lewat konstruktor, bukan `JdbcAsetDAO` (kelas konkret). `LayananDenda` menerima `AturanDenda` (interface) lewat konstruktornya, bukan `DendaFlat` atau `DendaProgresif`. Keduanya diberi dari luar (dependency injection), sehingga kelas itu tidak memutuskan sendiri pasangan konkretnya.

Dampak yang paling terasa adalah testability. Tes `LayananDenda` dapat memakai aturan palsu yang mengembalikan angka tetap, dan tes `JdbcPeminjamanDAO` dapat memakai `AsetDAO` palsu di memori, sehingga hanya bagian peminjamannya yang membutuhkan database PostgreSQL. Penyimpanan juga bisa diganti tanpa mengubah kode yang memakainya.

## Prinsip lain yang terlihat sekilas

`DapatDipinjam` hanya memuat satu metode, `bisaDipinjam()`, sehingga kelas yang mengimplementasikannya tidak dipaksa menerapkan metode yang tidak ia perlukan (Interface Segregation).
