# Aplikasi Pajak

Aplikasi desktop berbasis Java untuk pengelolaan administrasi perpajakan kendaraan. Proyek ini menggunakan JavaFX untuk antarmuka pengguna, Maven sebagai build tool, dan MySQL untuk penyimpanan data.

## Fitur yang Direncanakan

- Manajemen wajib pajak
- Manajemen petugas dan hak akses
- Manajemen data master jenis pajak, kendaraan, wilayah, metode pembayaran, dan NJKB
- Pengelolaan objek pajak dan tarif pajak
- Pembuatan tagihan dan perhitungan denda
- Pencatatan pembayaran
- Pencetakan kuitansi

Saat ini proyek masih dalam tahap pengembangan. Model dasar dan inisialisasi database sudah tersedia, sedangkan sebagian besar DAO, controller, dan halaman CRUD masih perlu dikembangkan.

## Teknologi

- Java 25
- JavaFX 27
- Maven
- MySQL
- JDBC MySQL Connector/J
- BCrypt

## Persyaratan

- JDK 25
- Maven 3.9 atau versi yang kompatibel
- MySQL Server atau MariaDB yang mendukung sintaks yang digunakan aplikasi
- Lingkungan desktop yang mendukung JavaFX

## Konfigurasi Database

Aplikasi menggunakan koneksi default berikut:

```text
Host: localhost
Port: 3306
Database: perpajakan
User: root
Password: (kosong)
```

Konfigurasi tersebut dapat diubah pada:

```text
src/main/java/aplikasi/perpajakan/Database/DatabaseConnection.java
```

Saat aplikasi dijalankan, `DatabaseConnection.initDatabase()` secara otomatis:

1. Membuat database `perpajakan` jika belum tersedia.
2. Membuat tabel yang diperlukan jika belum ada.
3. Menampilkan dialog error jika koneksi atau inisialisasi database gagal.

MySQL harus aktif dan kredensial pada `DatabaseConnection.java` harus memiliki izin untuk membuat database serta tabel.

Jika database lama sudah digunakan, perubahan struktur tabel mungkin perlu diterapkan secara manual. Untuk lingkungan pengembangan yang belum memiliki data penting, database dapat dihapus dan dibuat ulang agar skema dibuat dari awal.

## Instalasi dan Menjalankan

Clone repository, masuk ke folder proyek, lalu jalankan:

```bash
git clone <URL_REPOSITORY>
cd Aplikasi_Pajak
mvn clean compile
mvn clean javafx:run
```

Perintah `mvn clean javafx:run` akan memulai tampilan JavaFX utama aplikasi.

## Struktur Direktori

```text
src/main/java/aplikasi/perpajakan/
├── App.java                 # Titik masuk JavaFX dan inisialisasi database
├── SystemInfo.java          # Informasi versi Java dan JavaFX
├── Controller/              # Controller tampilan JavaFX
├── DAO/                     # Interface akses data
├── DAO/DAOImpl/             # Implementasi DAO
├── Database/                # Koneksi dan inisialisasi MySQL
├── Model/                   # Model data domain
└── Util/                    # Utilitas aplikasi

src/main/resources/aplikasi/perpajakan/View/
├── primary.fxml
└── secondary.fxml
```

## Status Pengembangan

Komponen yang sudah tersedia meliputi:

- Model domain utama untuk wajib pajak, petugas, kendaraan, wilayah, NJKB, tarif, objek pajak, tagihan, denda, pembayaran, dan kuitansi
- Koneksi serta inisialisasi skema MySQL
- Implementasi awal `JenisPajakDao`
- Tampilan JavaFX template utama dan sekunder

Tugas pengembangan berikutnya meliputi penyelesaian seluruh DAO dan implementasinya, halaman login serta manajemen petugas, CRUD data master, pengelolaan tagihan dan pembayaran, serta pencetakan kuitansi.

## Catatan Pengembangan

- Password petugas sebaiknya disimpan dalam bentuk hash BCrypt sebelum disimpan ke database.
- Jika `TableView` menggunakan `PropertyValueFactory`, tambahkan akses package model pada `module-info.java`:

  ```java
  opens aplikasi.perpajakan.Model to javafx.base;
  ```

- Tambahkan unit test pada direktori `src/test` untuk memvalidasi model dan DAO.
