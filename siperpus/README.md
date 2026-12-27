# SiPerpus

SiPerpus (Sistem Informasi Perpustakaan) adalah aplikasi desktop untuk mencatat data buku, anggota,
peminjaman, dan laporan perpustakaan. Proyek ini adalah contoh proyek akhir mata kuliah Pemrograman
Berbasis Objek 2, UNISKA Banjarmasin, dan menjadi acuan struktur proyek kelompok.

## Fitur

- Login petugas dengan kata sandi yang disimpan sebagai hash, dibatasi 3 kali percobaan.
- Tambah, ubah, hapus, dan cari data buku serta anggota.
- Peminjaman dengan pemeriksaan stok dan batas 3 buku per anggota, jatuh tempo 7 hari.
- Pengembalian dengan perhitungan denda Rp1.000 per hari keterlambatan.
- Laporan peminjaman per rentang tanggal dan status, rekap per buku, ekspor CSV, dan cetak.

## Prasyarat

| Perangkat | Versi yang diuji |
|---|---|
| JDK | 21 atau lebih baru |
| Apache NetBeans dengan Maven | Versi terbaru |
| MySQL atau MariaDB | MySQL 8.0 (Laragon) atau MariaDB 10.4 (XAMPP) |

## Instalasi

1. Clone repository ini, lalu buka foldernya di Apache NetBeans.
2. Jalankan MySQL, lalu jalankan skrip `database/pbo2_perpustakaan.sql` (melalui HeidiSQL atau
   phpMyAdmin). Skrip ini membuat ulang database `pbo2_perpustakaan` beserta data contoh.
3. Salin `config.example.properties` menjadi `config.properties`, lalu isi alamat, user, dan kata
   sandi MySQL Anda.
4. Jalankan proyek dengan Run Project (F6), lalu masuk dengan salah satu akun contoh.

| Username | Kata sandi |
|---|---|
| admin | admin123 |
| petugas | petugas123 |

Akun contoh hanya untuk latihan. Ganti kata sandinya jika aplikasi dipakai di luar kelas.

## Membuat File JAR

1. Di NetBeans, klik kanan proyek lalu pilih Clean and Build.
2. File `target/siperpus.jar` berisi aplikasi beserta FlatLaf dan MySQL Connector/J.
3. Letakkan `siperpus.jar` dan `config.properties` di folder yang sama, lalu jalankan dari folder
   tersebut:

```bash
java -jar siperpus.jar
```

## Struktur Paket

| Paket | Tanggung jawab |
|---|---|
| `model` | Data: `Buku`, `Anggota`, `Peminjaman`, `Pengguna`, dan data laporan |
| `dao`, `dao.jdbc`, `dao.memori` | Interface akses data, implementasi MySQL, dan implementasi memori untuk test |
| `service` | Aturan bisnis peminjaman dan autentikasi |
| `controller` | Menanggapi aksi pengguna dan menghubungkan view dengan service atau DAO |
| `view` | Tampilan Swing sebagai JPanel Form, JDialog Form, dan JFrame Form (file `.java` dan `.form`) |
| `util` | Validasi, format tanggal dan rupiah, serta ekspor CSV |
| `config` | Koneksi database |

## Pengujian

Klik kanan proyek, lalu pilih Test, atau jalankan `mvn test`. Seluruh 43 test tidak memerlukan
database karena memakai DAO di memori.

## Alur Kerja Git Tim

1. Buat branch untuk setiap fitur, misalnya `fitur/laporan-rekap`.
2. Commit kecil dengan pesan yang menjelaskan perubahan. Perubahan tampilan dilakukan di tab Design,
   dan file `.form` di-commit bersama file `.java`.
3. Push branch, lalu buat pull request ke `main` dan isi template pull request.
4. Minimal satu anggota lain mereview dan menyetujui sebelum merge.
5. Jangan pernah commit `config.properties` atau folder `target`.

## Tim dan Deklarasi AI

| Nama | NPM | Kontribusi utama |
|---|---|---|
| (isi) | (isi) | (isi) |

Tuliskan bagian yang dibantu AI, alat yang dipakai, dan cara tim memeriksa hasilnya. Setiap anggota
tetap harus mampu menjelaskan seluruh kode yang dikumpulkan.
