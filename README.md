# pbo2-2410010086

## P01 – Pengenalan PBO 2

### 1. Hasil Keluaran Program

#### a. Program HaloPBO2

Program `HaloPBO2` dibuat sebagai latihan awal untuk menampilkan keluaran program Java.

**Screenshot keluaran program:**

![Screenshot HaloPBO2](p01-halo-java/screenshot/outputHaloPbo2.png)

#### b. Program KartuMahasiswa

Program `KartuMahasiswa` dibuat untuk menampilkan informasi kartu mahasiswa melalui program Java.

**Screenshot keluaran program:**

![Screenshot HaloPBO2](p01-halo-java/screenshot/kartuMahasiswa.png)

### 2. Riwayat Commit Git

Riwayat commit digunakan untuk melihat perubahan yang telah disimpan pada repository.

**Screenshot hasil perintah `git log --oneline`:**

![Screenshot HaloPBO2](p01-halo-java/screenshot/gitLog--.png)

Screenshot menunjukkan riwayat commit repository dengan minimal dua commit.


## P02 – Perpustakaan Mini

### 1. Hasil Keluaran Program

#### a. Pencarian dan peminjaman Buku Skripsi 

Screenshot berikut menunjukkan keluaran program ketika melakukan pencarian buku dengan judul `Skripsi`.

![Hasil Pencarian Buku Skripsi](p02-perpustakaan-mini/dokumentasi/outputpo2.png)


### 2. Jawaban Eksperimen Praktikum 6

#### Eksperimen 1
Jawaban: [Terjadi error karena Koleksi merupakan abstract class, sehingga tidak dapat dibuat objek secara langsung menggunakan new. Koleksi harus diturunkan terlebih dahulu oleh class seperti Buku atau Majalah.]

#### Eksperimen 2
Jawaban: [Jika @Override masih ada, akan terjadi error pada compiler karena hitungdenda tidak sama dengan method hitungDenda yang ada pada interface. Jika @Override dihapus, error anotasi memang hilang, tetapi class Buku tetap tidak memenuhi method hitungDenda dari interface, sehingga tetap bermasalah.]

#### Eksperimen 3
Jawaban: [Saat program dijalankan, akan terjadi IllegalArgumentException dengan pesan "Judul tidak boleh kosong", karena constructor Koleksi melakukan validasi bahwa judul koleksi tidak boleh kosong.]

#### Eksperimen 4
Jawaban: [Hal tersebut melanggar encapsulation dan aturan bisnis peminjaman, karena status koleksi dapat diubah langsung dari luar class tanpa melalui method pinjam() atau kembalikan(). Seharusnya perubahan status dikendalikan oleh class Koleksi.]


## P03 – Komponen GUI

### 1. Hasil Form Pemesanan Tiket Travel

#### a. Tema Terang

Screenshot berikut menunjukkan tampilan Form Pemesanan Tiket Travel saat dijalankan menggunakan tema terang.

![Form Pemesanan Tiket Travel - Tema Terang](p03-komponen-gui/screenshot/modeTerang.png)

#### b. Tema Gelap

Screenshot berikut menunjukkan tampilan Form Pemesanan Tiket Travel saat dijalankan menggunakan tema gelap.

![Form Pemesanan Tiket Travel - Tema Gelap](p03-komponen-gui/screenshot/modeGelap.png)

### 2. Tampilan Design FormTiketTravel

Screenshot berikut memperlihatkan tab Design pada `FormTiketTravel`, termasuk jendela Navigator yang menampilkan komponen form.

![Design FormTiketTravel dengan Navigator](p03-komponen-gui/screenshot/tampilanDesign.png)

### 3. Refleksi Bagian G

**1. [Pertanyaan refleksi pertama]**

Jawaban: [Top-level container adalah wadah utama untuk menampilkan sebuah aplikasi,
contohnya JFrame. Intermediate container digunakan untuk mengelompokkan komponen
lain, contohnya JPanel. Sedangkan atomic component adalah komponen yang langsung
digunakan untuk menerima input atau menampilkan informasi, contohnya JButton atau
JLabel.
]

**2. [Pertanyaan refleksi kedua]**

Jawaban: [Karena JRadioButton yang berada dalam ButtonGroup yang sama hanya dapat
memilih satu pilihan pada satu waktu. Contohnya pada pilihan jenis kelamin, pengguna
hanya bisa memilih Laki-laki atau Perempuan, bukan keduanya sekaligus.]

**3. [Pertanyaan refleksi ketiga]**

Jawaban: [JComboBox lebih cocok digunakan ketika pilihan yang tersedia cukup banyak
sehingga lebih hemat tempat, misalnya pilihan program studi atau kota tujuan. Sedangkan
JRadioButton lebih cocok jika pilihannya sedikit dan ingin ditampilkan langsung, seperti
pilihan kelas tiket Ekonomi, Bisnis, dan Eksekutif.]

**4. [Pertanyaan refleksi keempat]**

Jawaban: [Karena initComponents() merupakan kode yang dibuat otomatis oleh GUI Builder
NetBeans. Jika diedit langsung, perubahan bisa tertimpa ketika tampilan diubah melalui tab
Design. Kode tambahan seperti event dan method dapat ditulis di luar blok initComponents(), misalnya pada constructor, event handler, atau method bantuan.]

**5. [Pertanyaan refleksi kelima]**

Jawaban: [Karena FlatLightLaf perlu dipasang terlebih dahulu agar tampilan komponen Swing
menggunakan tema FlatLaf sejak awal form dibuat. Jika dipanggil setelah form dibuat,
tampilan awal form bisa belum menggunakan tema yang diinginkan.]


## P04 – Layout Manager dan Desain Form

### 1. Hasil Praktikum

#### a. Tampilan Awal Form

Screenshot berikut menunjukkan tampilan awal form sebelum diperlebar.

![Tampilan Awal Form](p04-layout-manager/screenshots/tampilanAwal.png)

#### b. Tampilan Form Setelah Diperlebar

Screenshot berikut menunjukkan tampilan form setelah ukurannya diperlebar.

![Tampilan Form Setelah Diperlebar](p04-layout-manager/screenshots/sesudah-dilebarkan.png)

### 2. Perancangan Layout

#### a. Sketsa Tahap 1

![Sketsa Tahap 1](p04-layout-manager/screenshots/sketsa-tahap1.jpeg)

#### b. Tabel Rancangan Tahap 2

![Tabel Rancangan Tahap 2](p04-layout-manager/screenshots/tabelRancangan.png)

#### c. Design Navigator

![Tampilan Design Navigator](p04-layout-manager/screenshots/tampilan-design-navigator.png)

#### d. Hasil penilaian teman - Elvira Eri Saputri - 2410010461

Penilaian dilakukan untuk memeriksa tampilan Form Anggota Perpustakaan berdasarkan kriteria yang terdapat pada modul Praktikum P04. Pemeriksaan meliputi susunan label, pengelompokan isian, penggunaan placeholder, kesesuaian komponen, posisi tombol, jarak antar komponen, tampilan saat ukuran jendela berubah, serta penggunaan Layout Manager.

![Hasil Penilaian Teman](p04-layout-manager/screenshots/tabel-penilaian.png)

**Saran Perbaikan:**

Tambahkan placeholder pada isian yang memerlukan format pengisian agar memudahkan pengguna saat mengisi form.

### 3. Jawaban Eksperimen Praktikum 2

#### Eksperimen 1 – FlowLayout

Jawaban: FlowLayout mengatur komponen secara berurutan dari kiri ke kanan. Jika ruang pada baris tidak cukup, komponen akan berpindah ke baris berikutnya. Posisi komponen juga dapat diatur, misalnya rata tengah menggunakan `FlowLayout.CENTER`.

#### Eksperimen 2 – GridLayout

Jawaban: GridLayout membagi area menjadi baris dan kolom dengan ukuran sel yang sama. Jika jumlah baris diatur menjadi 0 dan jumlah kolom menjadi 2, komponen akan disusun dalam dua kolom. Untuk sembilan tombol, susunannya menjadi lima baris dengan satu sel tersisa pada baris terakhir.

#### Eksperimen 3 – BoxLayout

Jawaban: BoxLayout menyusun komponen secara vertikal atau horizontal sesuai arah yang ditentukan. Ukuran dan posisi komponen dapat dipengaruhi oleh ukuran komponen serta pengaturan alignment. Jarak antarkomponen dapat diatur agar tampilan lebih rapi.

### 4. Jawaban Eksperimen Praktikum 4

#### Eksperimen 1 – Weight X

Jawaban: Nilai `weightx` menentukan bagaimana ruang horizontal tambahan dibagikan kepada komponen. Jika `weightx` bernilai 0, komponen tidak mendapatkan bagian ruang horizontal tambahan berdasarkan nilai tersebut.

#### Eksperimen 2 – Posisi formPanel

Jawaban: Penempatan `formPanel` pada bagian `NORTH` membuat panel berada di bagian atas container. Jika ditempatkan pada bagian `CENTER`, panel berada di area tengah dan dapat memanfaatkan ruang yang tersedia sesuai pengaturan layout.

#### Eksperimen 3 – Minimum Size

Jawaban: Pengaturan ukuran minimum memengaruhi ukuran terkecil yang dapat digunakan oleh komponen atau panel. Jika batas ukuran minimum dihilangkan, ukuran komponen dapat menyesuaikan aturan layout dan ukuran container, sehingga tampilannya bisa berubah.

### 5. Refleksi Bagian G

**1. Apa perbedaan FlowLayout, BorderLayout, dan GridLayout?**

Jawaban: FlowLayout menyusun komponen secara berurutan dari kiri ke kanan. BorderLayout membagi container menjadi lima bagian, yaitu North, South, East, West, dan Center. GridLayout menyusun komponen dalam bentuk baris dan kolom dengan ukuran sel yang sama.

**2. Apa yang terjadi jika jumlah baris pada GridLayout diatur menjadi 0?**

Jawaban: Jika jumlah baris diatur menjadi 0, jumlah baris akan menyesuaikan jumlah komponen berdasarkan jumlah kolom yang ditentukan.

**3. Apa fungsi weightx dan weighty pada GridBagConstraints?**

Jawaban: `weightx` mengatur pembagian ruang horizontal tambahan, sedangkan `weighty` mengatur pembagian ruang vertikal tambahan kepada komponen.

**4. Mengapa pengaturan layout penting dalam pembuatan antarmuka?**

Jawaban: Pengaturan layout membantu menyusun komponen agar rapi dan teratur. Layout juga membantu tampilan menyesuaikan ukuran container sehingga antarmuka lebih mudah digunakan.

**5. Apa fungsi Design Navigator pada NetBeans?**

Jawaban: Design Navigator membantu melihat susunan komponen yang terdapat pada form. Dengan fitur ini, komponen lebih mudah ditemukan dan dipilih saat merancang antarmuka menggunakan GUI Builder.

### Deklarasi Penggunaan AI p04

Dalam pengerjaan praktikum ini, saya menggunakan AI sebagai alat bantu untuk memahami materi, mencari referensi penjelasan, dan membantu menyusun dokumentasi pada README. Seluruh proses pengerjaan dan penyesuaian program dilakukan sesuai dengan materi praktikum yang dipelajari.


# P05 — Event Handling

## 1. Tabel Pengamatan Praktikum 2

| No. | Tindakan | Event yang tercatat |
|---|---|---|
| 1 | Mengarahkan kursor ke tombol, lalu menjauhkannya | `mouseEntered` ketika kursor masuk dan `mouseExited` ketika kursor keluar |
| 2 | Mengklik tombol Klik saya | `actionPerformed` |
| 3 | Mencentang lalu menghapus centang Aktifkan fitur | `itemStateChanged` setiap kali status centang berubah |
| 4 | Mengganti pilihan dari Pagi menjadi Malam | `itemStateChanged` untuk pilihan yang berubah, termasuk status pilihan lama dan pilihan baru |
| 5 | Mengklik isian, lalu mengetik kata "abc" | `focusGained` ketika isian mendapat fokus dan `keyTyped` ketika karakter diketik |
| 6 | Mengklik tombol setelah mengetik di isian | `focusLost` ketika isian kehilangan fokus dan `actionPerformed` ketika tombol diklik |

**Catatan:** Urutan event dapat berbeda sesuai interaksi pengguna. Tabel akhir disesuaikan dengan catatan yang benar-benar muncul pada `logArea`.

Bukti tabel pengamatan:

![Tabel pengamatan Praktikum 2](p05-event-handling/screenshots/table-pengamatan-p2.png)

## 2. Jawaban Eksperimen Praktikum 3 — Konversi Suhu

### Eksperimen 1: Menghapus pemeriksaan `ItemEvent.SELECTED`

Jika pemeriksaan `evt.getStateChange() == ItemEvent.SELECTED` dihapus, pesan `item berubah` akan tercetak **dua kali** ketika pilihan Combo Box diganti, karena event dipanggil untuk pilihan lama yang dilepas dan pilihan baru yang dipilih.

### Eksperimen 2: Mengganti `keyReleased` menjadi `keyPressed`

Hasil terlihat terlambat satu karakter karena `keyPressed` terjadi sebelum karakter dimasukkan ke dalam teks. Akibatnya, metode `konversi()` membaca isi isian sebelum karakter terbaru ditambahkan.

### Eksperimen 3: Menghapus blok `try-catch`

Ketika huruf dimasukkan, `Double.parseDouble()` tidak dapat mengubah teks tersebut menjadi angka. Akibatnya, terjadi `NumberFormatException` dan pesan error atau stack trace ditampilkan pada jendela Output jika exception tidak ditangani.

## 3. Jawaban Eksperimen Praktikum 4 — Kalkulator Sederhana

### Eksperimen 1: Membuat event tombol kali dua kali

Jika event `actionPerformed` dibuat melalui GUI Builder sementara lambda pada konstruktor tetap digunakan, satu klik dapat menjalankan kedua listener. Pesan `kali` akan tercetak dua kali apabila perintah tersebut ditambahkan pada kedua listener.

Sebaiknya satu tombol hanya memakai satu cara penanganan event agar perhitungan tidak dijalankan berulang kali.

### Eksperimen 2: Menambahkan tombol modulus (%)

Perubahan yang dilakukan pada tab Design adalah menambahkan tombol `%` pada panel operator dan mengatur teks serta nama variabel tombol tersebut.

Pada tab Source, tambahkan event untuk tombol `%`, lalu tambahkan logika operasi modulus pada metode `hitung()`. Operasi modulus menggunakan operator `%` untuk memperoleh sisa pembagian. Contohnya, `10 % 3` menghasilkan `1`.

### Eksperimen 3: Kursor setelah tombol Hapus ditekan

Kursor langsung kembali ke isian angka pertama karena metode `hapus()` menjalankan `angka1Field.requestFocusInWindow()`. Perintah ini meminta agar isian angka pertama kembali mendapatkan fokus sehingga pengguna dapat langsung mengetik angka baru.

## 4. Peta Event Form Anggota Perpustakaan

| No. | Komponen | Event | Fungsi |
|---|---|---|---|
| 1 | `persetujuanCheckBox` | `itemStateChanged` | Mengaktifkan tombol Daftar jika persetujuan dicentang dan menonaktifkannya jika centang dihapus |
| 2 | `batalBtn` | `actionPerformed` | Mengosongkan seluruh isian, menghapus pilihan, dan mengembalikan fokus ke NPM |
| 3 | `daftarBtn` | `actionPerformed` | Menampilkan ringkasan data anggota melalui `JOptionPane` |
| 4 | `npmField` | `keyReleased` | Memperbarui jumlah digit NPM yang telah dimasukkan |
| 5 | `FormAnggotaPerpustakaan` | `windowClosing` | Menampilkan dialog konfirmasi sebelum form ditutup |

Pengaturan `defaultCloseOperation` pada form menggunakan `DO_NOTHING_ON_CLOSE` agar jendela tidak langsung tertutup sebelum pengguna memberikan konfirmasi.

## 5. Bukti Tangkapan Layar

### 5.1 Properties — Events Tombol Daftar

Screenshot berikut menunjukkan pengaturan event pada tombol Daftar di jendela Properties NetBeans.

![Properties Events tombol Daftar](p05-event-handling/screenshots/events-daftarbutton.png)

### 5.2 Dialog Ringkasan

Dialog ringkasan menampilkan data anggota yang dimasukkan melalui form setelah tombol Daftar diklik.

![Dialog ringkasan](p05-event-handling/screenshots/dialog-rigkasan.png)

### 5.3 Dialog Konfirmasi Keluar

Dialog konfirmasi muncul ketika pengguna menekan tombol X pada jendela. Pilihan Yes digunakan untuk menutup form, sedangkan No membuat form tetap terbuka.

![Dialog konfirmasi keluar](p05-event-handling/screenshots/dialog-konfirmasi.png)

## 6. Deklarasi Penggunaan AI

Dalam pengerjaan praktikum ini, saya menggunakan **ChatGPT dari OpenAI** sebagai alat bantu untuk memahami materi event handling, memeriksa logika event pada form, membantu menyusun jawaban eksperimen, serta merapikan dokumentasi README.

Kode program, hasil pengamatan, dan tangkapan layar tetap diperiksa berdasarkan implementasi dan pengujian yang dilakukan pada aplikasi NetBeans.

# P06 – Validasi Input dan Kegunaan

## 1. Foto atau Pindaian Lembar Peer Review

Lembar peer review dari peninjau Elvira Eri Saputri:

![Lihat Screenshot Peer Review](p06-validasi-input/screenshots/peer-review.png)


## 2. Tabel Temuan, Perbaikan, dan Commit

| Temuan dari Teman | Perbaikan yang Dilakukan | Commit |
|---|---|---|
| Penerapan mnemonic dan `labelFor` belum konsisten pada seluruh komponen. | Menambahkan mnemonic dan menghubungkan setiap label dengan komponen isian menggunakan `labelFor` secara konsisten. | Update P06: validasi input dan peer review |
| Pilihan Program Studi masih dapat dianggap valid saat kosong dan Jenis Anggota belum diwajibkan untuk dipilih. | Menambahkan validasi agar Program Studi dan Jenis Anggota wajib dipilih sebelum pendaftaran diproses. | Update P06: validasi input dan peer review |
| Akses keyboard melalui mnemonic belum diterapkan pada seluruh tombol dan label. | Melengkapi mnemonic pada tombol dan label yang diperlukan agar dapat diakses menggunakan keyboard. | Update P06: validasi input dan peer review |

## 3. Screenshot Form dengan Pesan Kesalahan

![Lihat Screenshot Pesan Kesalahan](p06-validasi-input/screenshots/sesudah-data-salah.png)

## 4. Screenshot Jendela Navigator

![Lihat Screenshot Jendela Navigator](p06-validasi-input/screenshots/navigator.png)

## 5. Jawaban Eksperimen Praktikum 4

**1. Ketik huruf pada isian NPM. Apa yang terjadi dan baris mana di `npmFieldKeyTyped` yang menyebabkannya?**

Huruf tidak dapat dimasukkan ke dalam isian NPM karena isian tersebut hanya menerima angka. Hal ini disebabkan oleh kondisi `!Character.isDigit(evt.getKeyChar())` yang memeriksa karakter. Jika karakter bukan angka, `evt.consume()` membatalkan input tersebut.

**2. Isi email dengan `siti@`, lalu tekan Tab. Kapan pesan kesalahan muncul?**

Pesan kesalahan muncul ketika isian email kehilangan fokus setelah tombol Tab ditekan. Hal ini terjadi karena event `focusLost` memanggil method `periksaEmail()` untuk memeriksa format email.

**3. Klik isian Nama tanpa mengetik, lalu tekan Tab. Mengapa tidak ada pesan kesalahan?**

Tidak ada pesan kesalahan karena pada event `focusLost` terdapat kondisi `if (!namaField.getText().isBlank())`. Artinya, validasi hanya dilakukan jika isian Nama tidak kosong. Isian kosong baru diperiksa ketika tombol Daftar diklik.

**4. Centang persetujuan, lalu klik Daftar dengan form kosong. Isian mana yang mendapat fokus?**

Isian NPM mendapat fokus karena menjadi isian pertama yang diperiksa dan mengalami kesalahan. Program menyimpan isian yang tidak valid ke dalam daftar, kemudian mengarahkan fokus ke kesalahan pertama menggunakan `salah.get(0).requestFocusInWindow()`.

**5. Tekan tombol Alt bersama huruf N. Isian mana yang mendapat fokus, dan properti apa yang mengaturnya?**

Isian Nama mendapat fokus melalui mnemonic pada label Nama. Properti `displayedMnemonic` digunakan untuk menentukan huruf pintasan, sedangkan `labelFor` menghubungkan label dengan komponen isian.

**6. Isi beberapa isian, lalu klik Batal dan pilih No. Apakah data tetap ada?**

Ya, data yang sudah diisi tetap ada karena ketika pengguna memilih No, method `batal()` menjalankan `return` sehingga proses mengosongkan form tidak dilanjutkan.

## 6. Deklarasi Penggunaan AI

AI yang digunakan adalah ChatGPT. AI dimanfaatkan untuk membantu memahami materi praktikum, memeriksa kode program, memberikan saran perbaikan berdasarkan hasil peer review, dan membantu menyusun dokumentasi README.


# P07 – Tabel dan Menu

## Jawaban Eksperimen Praktikum 5

**1. Apakah tabel langsung berubah setelah `fireTableRowsInserted(baris, baris);` dijadikan komentar?**

Tidak. Data memang bertambah, tetapi tabel tidak langsung diperbarui karena tidak menerima pemberitahuan perubahan dari model.

**2. Nama siapa yang muncul saat Ahmad Fauzi dipilih lalu klik Hapus dan pilih No?**

Nama yang muncul adalah Budi Santoso. Hal ini karena nomor baris yang terlihat berbeda dengan nomor baris pada model.

**3. Apa yang terjadi jika dialog diubah menjadi tidak modal (`false`)?**

Jendela utama tetap bisa diklik saat dialog terbuka. Akibatnya, proses penambahan kontak bisa berjalan sebelum dialog selesai diisi.

**4. Mengapa Ctrl+E dan Ctrl+D tidak bekerja saat tidak ada baris yang dipilih?**

Karena tombol Ubah dan Hapus hanya aktif jika ada baris yang dipilih. Sedangkan tombol Tambah selalu aktif.

**5. Baris apa yang berubah di `initComponents()` setelah accelerator Hapus diubah menjadi Delete?**

Baris `hapusItem.setAccelerator()` berubah dari kombinasi Ctrl+D menjadi tombol Delete tanpa Ctrl.

**6. Apa error yang muncul jika model dibuat setelah `initComponents()`?**

Terjadi `NullPointerException` karena model belum dibuat saat `initComponents()` menggunakannya.

# P07 – Mini Proyek Katalog Buku Perpustakaan

## Video Demo

[Klik di sini untuk menonton video demo Katalog Buku](https://drive.google.com/file/d/1dWDA7ix2HWB9ViZ6Y2DoinU34cQeukQn/view?usp=sharing)

## Deklarasi Penggunaan AI

AI yang digunakan adalah ChatGPT. AI dimanfaatkan untuk membantu memahami materi praktikum, memeriksa kode program, dan membantu menyusun dokumentasi.

# P10 – MVC - SiPerpus

## Jawaban Eksperimen Praktikum 6

### 1. Mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`

Setelah program dijalankan, tabel buku menjadi kosong dan muncul status **"Menampilkan 0 buku"**. Hal ini karena `denganContoh()` yang sebelumnya digunakan untuk mengisi lima buku contoh sudah tidak dipanggil lagi.

Bagian yang perlu diubah hanya satu baris pada kelas `AplikasiBuku`. Kelas `PanelBuku` dan `BukuController` tidak perlu diubah karena keduanya menggunakan interface `BukuDao`.

### 2. Menambahkan buku dengan kode PBO-001

Saat menekan tombol Simpan, muncul pesan **"Kode PBO-001 sudah dipakai buku lain."** Setelah pesan ditutup, form tambah buku muncul kembali dengan isian sebelumnya.

Hal ini terjadi karena pada method `tambah()` di kelas `BukuController` terdapat perulangan `while (true)`. Perulangan ini membuat form dibuka kembali jika kode buku sudah digunakan, tetapi isian sebelumnya tetap tersimpan. Perulangan akan berhenti jika kode buku sudah benar atau pengguna memilih Batal.

### 3. Memindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`

Jika pemanggilan `dao.hapus` dipindahkan ke `PanelBuku`, maka kelas tersebut harus mengenal DAO secara langsung.

Hal ini kurang tepat karena tidak sesuai dengan konsep MVC. `PanelBuku` seharusnya hanya bertugas menampilkan data dan menerima aksi pengguna. Sementara itu, proses pengolahan data menjadi tanggung jawab controller.

Dengan begitu, jika penyimpanan data nantinya diganti dari memori ke MySQL, bagian tampilan tidak perlu ikut diubah.

### 4. Menambahkan `List<Buku> stokHabis();` pada interface `BukuDao`

Kelas yang mengalami error saat kompilasi adalah `BukuDaoMemori`.

Penyebabnya karena kelas tersebut menggunakan `implements BukuDao`, sehingga wajib memiliki semua method yang sudah didefinisikan pada interface `BukuDao`. Karena method `stokHabis()` belum dibuat di `BukuDaoMemori`, program mengalami error.

Sementara itu, `BukuController` dan `PanelBuku` tidak langsung mengalami error karena keduanya hanya menggunakan method yang sudah tersedia.

### 5. Menambahkan tombol Cetak ke `tombolPanel` tanpa membuat event

Agar tombol Cetak dapat berfungsi, perlu dilakukan perubahan pada `PanelBuku` dan `BukuController`.

Pada `PanelBuku`, tambahkan getter `getCetakButton()` agar tombol bisa diakses oleh controller. Selanjutnya, pada `BukuController`, tambahkan event listener untuk menentukan tindakan ketika tombol Cetak ditekan.

Hal ini karena `PanelBuku` bertugas menampilkan komponen, sedangkan `BukuController` bertugas mengatur aksi pengguna dan menghubungkan tampilan dengan pengolahan data.

### Deklarasi Penggunaan AI

Alat yang digunakan: Claude (Anthropic).

Keperluan: memahami modul Praktikum 10, memandu pembuatan proyek p10-mvc-siperpus di NetBeans, memperbaiki error, dan membantu menyusun draf jawaban eksperimen yang kemudian saya periksa sendiri.

# p11-jdbc-dasar

## Tangkapan Layar Keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](p11-jdbc-dasar/screenshoots/CRUDAnggotaKonsol.png)

## Jawaban Eksperimen Praktikum 6

1. **MySQL dihentikan, lalu `UjiKoneksi` dijalankan.** Muncul pesan "Koneksi gagal: ..." karena aplikasi tidak bisa menghubungi server MySQL yang sedang mati.
2. **`config.properties` diganti nama menjadi `config.txt`.** Terjadi `IllegalStateException` dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase`, karena file konfigurasi tidak ditemukan.
3. **Kode `PBO-101` diubah menjadi `PBO-001`.** INSERT ditolak karena kode sudah dipakai buku lain. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode`.
4. **Baris `ps.setString(1, "%" + kata + "%")` dihapus.** Terjadi `SQLException` karena parameter `?` pada query belum diisi nilai.

## Deklarasi Penggunaan AI

Alat yang digunakan: Claude (Anthropic).
Keperluan: memahami modul, membantu menyiapkan kode dan memperbaiki error, serta menyusun draf jawaban eksperimen yang saya periksa dengan menjalankannya sendiri.

# p12-dao-jdbc-siperpus

Tugas Pertemuan 12 PBO 2: Integrasi GUI dan Database dengan DAO.
Putri Sal Sabila (2410010086)

Data buku pada aplikasi SiPerpus disimpan di MySQL (database `pbo2_perpustakaan`) melalui `BukuDaoJdbc`. View dan controller dari Pertemuan 10 tetap dipakai.

## Cara Menjalankan

1. Start MySQL di XAMPP.
2. Impor skrip di folder `database` lewat phpMyAdmin.
3. Salin `config.example.properties` menjadi `config.properties`.
4. Clean and Build, lalu Run `AplikasiBuku`.

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1: tambah buku, tutup aplikasi, jalankan lagi

Buku yang saya tambahkan: IOT-001, Smart Security, Joko Awar, tahun 2024, stok 2.

Setelah aplikasi ditutup dan dijalankan lagi, buku IOT-001 **tetap tampil** di tabel (9 buku), karena disimpan di tabel `buku` pada MySQL. Pada aplikasi Pertemuan 10 (`BukuDaoMemori`) buku yang ditambahkan **hilang** dan daftar kembali ke data contoh, karena data hanya disimpan di `List` dalam memori selama aplikasi berjalan.

### Eksperimen 2: hapus buku PBO-001

Penghapusan **ditolak** karena buku PBO-001 sudah dipakai di tabel `peminjaman`, sehingga foreign key di MySQL melarang baris buku itu dihapus. MySQL melempar `SQLIntegrityConstraintViolationException`. Exception itu ditangkap di method `hapus()` pada `BukuDaoJdbc`, lalu dibungkus menjadi `DataAksesException` dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Pesan itu diteruskan ke `BukuController.jalankan()`, yang menampilkannya lewat `view.tampilkanKesalahan()`.

Pesan yang tampil di layar saya: kotak "Tidak Dapat Diproses" berisi "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." dengan detail dari MySQL: *Cannot delete or update a parent row: a foreign key constraint fails (`pbo2_perpustakaan`.`peminjaman`, CONSTRAINT `fk_peminjaman_buku` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`id`))*.

### Eksperimen 3: MySQL dihentikan, lalu klik Cari

Yang tampil adalah kotak pesan "Tidak Dapat Diproses" berisi "Data buku gagal dibaca." dengan detail *Communications link failure. The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.* Aplikasi **tidak berhenti**, karena `SQLException` dibungkus menjadi `DataAksesException` dan ditangkap di satu tempat, yaitu `jalankan()` di controller. Setelah MySQL dijalankan lagi, tombol Cari berfungsi normal.

### Eksperimen 4: UPDATE lewat phpMyAdmin, lalu klik Cari

Tabel di aplikasi **langsung berubah** menjadi "Pro Git Edisi 2". Alasannya, setiap kali Cari ditekan, controller memanggil `muatData()`, lalu DAO menjalankan `SELECT` baru ke database. Aplikasi tidak menyimpan salinan data, sehingga yang tampil selalu isi MySQL saat itu juga.

### Eksperimen 5: kembali ke `BukuDaoMemori.denganContoh()`

Aplikasi **tetap berjalan** walaupun MySQL mati dan menampilkan 5 buku contoh dari memori, karena `BukuDaoMemori` hanya memakai `List` di memori dan tidak membuka koneksi database. Ini menunjukkan controller dan view hanya mengenal interface `BukuDao`, jadi cukup mengganti satu baris di `AplikasiBuku` untuk berpindah antara memori dan MySQL. Setelah percobaan, kode saya kembalikan ke `new BukuDaoJdbc()`.

## Deklarasi Penggunaan AI

Alat: Claude (Anthropic).

Keperluan:
- Menyiapkan berkas kode Praktikum 2 sampai 6 (`Database`, `DataAksesException`, `BukuDaoJdbc`, `BukuController`, `AplikasiBuku`). Kodenya mengikuti kode di Modul P12; saya menyalinnya ke proyek, menjalankannya, dan memeriksanya.
- Membantu menjelaskan konsep DAO, JDBC, dan penanganan exception.
- Menyusun draf jawaban eksperimen, yang kemudian saya cocokkan dengan hasil percobaan di laptop saya.

Setiap eksperimen saya jalankan sendiri, dan saya dapat menjelaskan isi kode yang dikumpulkan.


# p13-exception-junit

## Tangkapan Layar Test Results (33 test lulus)

![Test Results 33 test lulus](p13-exception-junit/screenshots/test-33.png)

`PerpanjanganTest.java` tidak diubah. Method `perpanjang` ditulis di `PeminjamanService`.

## Catatan Hasil Eksperimen Praktikum 6

1. **`DENDA_PER_HARI` diubah menjadi 2000.** Test yang gagal: `kembaliTerlambatDikenaiDenda` (diharapkan 3000, hasilnya 6000) dan dua baris `hitungDendaSesuaiHariTerlambat` (1 hari dan 5 hari, karena hasilnya 2000 dan 10000). Artinya test menjaga agar tarif denda tetap Rp1.000 per hari.
2. **`Math.max(0, hariTerlambat)` dihapus.** Test yang gagal: satu baris `hitungDendaSesuaiHariTerlambat` untuk -2 hari (diharapkan 0, hasilnya -2000). Artinya buku yang dikembalikan sebelum jatuh tempo malah dihitung denda negatif. `Math.max` memastikan denda tidak pernah di bawah nol.
3. **Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar.** Test yang gagal: `kembalikanDuaKaliDitolak`, karena pengembalian kedua tidak lagi melempar `AturanPeminjamanException`. Tanpa pemeriksaan ini, stok buku bisa bertambah dua kali.
4. **`@BeforeEach` pada `PeminjamanServiceTest` dihapus.** Delapan test yang memakai `service`, `bukuDao`, dan `anggota` gagal dengan `NullPointerException` karena data tidak pernah disiapkan. Test `hitungDendaSesuaiHariTerlambat` tetap lulus karena hanya memanggil method static.

Semua kode sudah dikembalikan seperti semula setelah tiap eksperimen.

## Deklarasi Penggunaan AI

Alat yang digunakan: Claude (Anthropic).

Keperluan: membantu menyusun kode awal method `perpanjang`, struktur proyek, dan draf catatan eksperimen. Test dan eksperimen saya jalankan sendiri di komputer saya.

# p14-transaksi-laporan

Praktikum Pemrograman Berbasis Objek 2, Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan.
Aplikasi SiPerpus dengan halaman Buku, Anggota, Peminjaman, dan Laporan yang terhubung ke MySQL lewat DAO JDBC.

## Cara menjalankan

1. Jalankan MySQL (XAMPP) dan import `database/pbo2_perpustakaan.sql`.
2. Salin `config.example.properties` menjadi `config.properties`. File ini tidak diunggah ke GitHub.
3. Buka di Apache NetBeans, pilih **Build**, lalu jalankan `AplikasiSiPerpus`.

## Tangkapan Layar Test Results (39 test lulus)

![Test Results 39 test lulus](p14-transaksi-laporan/screenshoots/p14.png)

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


## SiPerpus
## Catatan Hasil Eksperimen Praktikum 4

1. **Kata sandi salah tiga kali.** Percobaan pertama dan kedua menampilkan pesan "Username atau kata sandi salah" beserta sisa percobaan. Pada percobaan ketiga, aplikasi menampilkan pesan bahwa login gagal 3 kali, lalu aplikasi ditutup. `LoginController` menghitung kegagalan dan menutup dialog saat batas `BATAS_PERCOBAAN` (3) tercapai. Karena tidak ada pengguna yang berhasil login, `AplikasiSiPerpus` menjalankan `System.exit(0)`.
2. **Username `admin` dengan spasi di awal dan akhir.** Login tetap berhasil. Spasi dibuang oleh `username.trim()` pada method `login` di `AutentikasiService` sebelum username dicari di database.
3. **`config.properties` dipindahkan dari folder JAR.** Muncul pesan "Database tidak dapat dihubungi. Pastikan MySQL aktif dan config.properties sudah benar", dengan detail bahwa file `config.properties` tidak ditemukan. Kelas `Database` membaca file itu saat koneksi dibuka dan melempar `DataAksesException` jika tidak ada, lalu `LoginController` menampilkan pesannya.
4. **`SELECT SHA2('admin123', 256)`.** Hasilnya sama dengan isi kolom `password_hash` untuk `admin`, yaitu `240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9`. Aplikasi menghitung SHA-256 dari kata sandi yang diketik (`AutentikasiService.hash`), lalu mencocokkannya dengan hash di database. Kata sandi asli tidak pernah disimpan. Hash milik `petugas` berbeda karena kata sandinya berbeda.
