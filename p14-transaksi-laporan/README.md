# p14-transaksi-laporan

Praktikum Pemrograman Berbasis Objek 2, Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan.
Aplikasi SiPerpus dengan halaman Buku, Anggota, Peminjaman, dan Laporan yang terhubung ke MySQL lewat DAO JDBC.

## Cara menjalankan

1. Jalankan MySQL (XAMPP) dan import `database/pbo2_perpustakaan.sql`.
2. Salin `config.example.properties` menjadi `config.properties`. File ini tidak diunggah ke GitHub.
3. Buka di Apache NetBeans, pilih **Build**, lalu jalankan `AplikasiSiPerpus`.

## Tangkapan Layar Test Results (39 test lulus)

![Test Results 39 test lulus](screenshoots/NAMA_FILE.png)

## Jawaban Eksperimen Praktikum 6

1. **`IS NULL` diganti `= NULL` di `peminjamanAktif`.** Tabel "Buku yang belum dikembalikan" menjadi kosong. Di SQL, perbandingan dengan NULL memakai `=` tidak pernah bernilai benar, sehingga tidak ada baris yang cocok. Untuk memeriksa NULL harus memakai `IS NULL`.
2. **Meminjamkan buku kepada anggota yang sama sampai empat kali.** Pada percobaan keempat muncul peringatan bahwa anggota sudah meminjam 3 buku dan harus mengembalikan salah satu terlebih dahulu. Pesan itu dibuat oleh `PeminjamanService` (melempar `AturanPeminjamanException`), lalu `PeminjamanController` menampilkannya lewat `PanelPeminjaman`.
3. **Stok langsung berubah di tab Buku setelah pengembalian.** `PeminjamanService.kembalikan` sudah menambah stok di database saat transaksi dicatat. Setiap tab dibuka, `JendelaUtama` menjalankan aksi `segarkan` milik halaman itu (lewat event `stateChanged`), sehingga data stok dibaca ulang dari database tanpa menekan tombol apa pun.

## Jawaban Eksperimen Tugas 2

1. **Filter Terlambat pada 01/09/2026 sampai 30/09/2026.** Status Terlambat berarti belum dikembalikan dan jatuh tempo lebih awal dari tanggal acuan, yaitu hari ini (`LocalDate.now()`). Karena hari ini berubah, jumlah peminjaman yang dianggap terlambat ikut berubah. Peminjaman yang kemarin masih berstatus Dipinjam bisa menjadi Terlambat hari ini.
2. **Ekspor CSV lalu buka di Excel.** Kolom Denda dapat dijumlahkan dengan `SUM` karena nilainya diekspor sebagai angka (misalnya 3000), bukan teks seperti "Rp3.000". Pemisah titik koma dan penanda UTF-8 membuat Excel berbahasa Indonesia membaca kolom dan huruf dengan benar.
3. **Cetak ke Microsoft Print to PDF.** Judul "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026" muncul di bagian atas halaman, dan nomor halaman ("Halaman 1") muncul di bagian bawah.

## Deklarasi Penggunaan AI

Alat yang digunakan: Claude (Anthropic).

Keperluan: membantu menyusun kerangka proyek, kode DAO, controller, dan halaman, serta draf jawaban eksperimen. Aplikasi dan test saya jalankan sendiri di komputer saya.
