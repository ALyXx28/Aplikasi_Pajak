package aplikasi.perpajakan.Database;

import java.sql.*;

public class DatabaseConnection {
    private static final String BASE_URL = "jdbc:mysql://localhost:3306";
    private static final String URL = BASE_URL + "/perpajakan";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static final String[] TABEL = {
            """
                    CREATE TABLE IF NOT EXISTS wajib_pajak (
                        npwp_nik VARCHAR(25) NOT NULL PRIMARY KEY,
                        nama_wp VARCHAR(150) NOT NULL,
                        jenis_wp ENUM('PERORANGAN', 'BADAN', 'INSTANSI_PEMERINTAH') NOT NULL,
                        nama_penanggung_jawab VARCHAR(120),
                        alamat TEXT NOT NULL,
                        no_telepon VARCHAR(20),
                        email VARCHAR(100),
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1,
                        tanggal_buat TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS jenis_pajak (
                        kode_jenis VARCHAR(15) NOT NULL PRIMARY KEY,
                        nama_jp VARCHAR(100) NOT NULL,
                        deskripsi TEXT,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS petugas (
                        kode_nip VARCHAR(25) NOT NULL PRIMARY KEY,
                        nama_petugas VARCHAR(100) NOT NULL,
                        username VARCHAR(50) NOT NULL UNIQUE,
                        password VARCHAR(255) NOT NULL,
                        role ENUM('ADMIN', 'OPERATOR', 'KASIR') NOT NULL,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS metode_pembayaran (
                        kode_metode VARCHAR(15) NOT NULL PRIMARY KEY,
                        nama_metode VARCHAR(60) NOT NULL,
                        keterangan VARCHAR(150),
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS wilayah (
                        kode_wilayah VARCHAR(20) NOT NULL PRIMARY KEY,
                        nama_samsat VARCHAR(100) NOT NULL,
                        kabupaten_kota VARCHAR(80) NOT NULL,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS jenis_kendaraan (
                        kode_jk VARCHAR(15) NOT NULL PRIMARY KEY,
                        nama_jk VARCHAR(60) NOT NULL,
                        bobot DECIMAL(6,3) NOT NULL DEFAULT 1.000,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS njkb (
                        id_njkb INT AUTO_INCREMENT PRIMARY KEY,
                        kode_jk VARCHAR(15) NOT NULL,
                        merek VARCHAR(60) NOT NULL,
                        tipe VARCHAR(120) NOT NULL,
                        tahun_pembuatan SMALLINT NOT NULL,
                        kapasitas_cc INT NOT NULL,
                        nilai_njkb DECIMAL(15,2) NOT NULL,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1,
                        UNIQUE KEY uq_njkb (merek, tipe, tahun_pembuatan),
                        FOREIGN KEY (kode_jk) REFERENCES jenis_kendaraan (kode_jk) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS tarif_pajak (
                        id_tarif INT AUTO_INCREMENT PRIMARY KEY,
                        kode_jenis VARCHAR(15) NOT NULL,
                        kode_jk VARCHAR(15) NOT NULL,
                        nama_tarif VARCHAR(100) NOT NULL,
                        persentase_pkb DECIMAL(5,2) NOT NULL DEFAULT 0.00,
                        nominal_swdkllj DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        biaya_admin DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        persentase_denda_bulanan DECIMAL(6,4) NOT NULL DEFAULT 0.0000,
                        maksimal_bulan_denda INT NOT NULL DEFAULT 24,
                        kepemilikan_ke INT NOT NULL DEFAULT 1,
                        tahun_berlaku SMALLINT NOT NULL,
                        status_aktif TINYINT(1) NOT NULL DEFAULT 1,
                        UNIQUE KEY uq_tarif (kode_jenis, kode_jk, kepemilikan_ke, tahun_berlaku),
                        FOREIGN KEY (kode_jenis) REFERENCES jenis_pajak (kode_jenis) ON UPDATE CASCADE,
                        FOREIGN KEY (kode_jk) REFERENCES jenis_kendaraan (kode_jk) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS objek_pajak (
                        no_polisi VARCHAR(12) NOT NULL PRIMARY KEY,
                        npwp_nik VARCHAR(25) NOT NULL,
                        kode_jenis VARCHAR(15) NOT NULL,
                        kode_wilayah VARCHAR(20) NOT NULL,
                        id_njkb INT NOT NULL,
                        no_rangka VARCHAR(30) NOT NULL UNIQUE,
                        no_mesin VARCHAR(30) NOT NULL UNIQUE,
                        warna VARCHAR(40),
                        kepemilikan_ke INT NOT NULL DEFAULT 1,
                        status_objek ENUM('AKTIF', 'NONAKTIF', 'DIJUAL', 'HILANG', 'BLOKIR', 'HAPUS') NOT NULL DEFAULT 'AKTIF',
                        FOREIGN KEY (npwp_nik) REFERENCES wajib_pajak (npwp_nik) ON UPDATE CASCADE,
                        FOREIGN KEY (kode_jenis) REFERENCES jenis_pajak (kode_jenis) ON UPDATE CASCADE,
                        FOREIGN KEY (kode_wilayah) REFERENCES wilayah (kode_wilayah) ON UPDATE CASCADE,
                        FOREIGN KEY (id_njkb) REFERENCES njkb (id_njkb) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS tagihan (
                        nomor_tagihan VARCHAR(35) NOT NULL PRIMARY KEY,
                        no_polisi VARCHAR(12) NOT NULL,
                        id_tarif INT NOT NULL,
                        tahun_pajak SMALLINT NOT NULL,
                        tanggal_terbit DATE NOT NULL,
                        tanggal_jatuh_tempo DATE NOT NULL,
                        nilai_njkb DECIMAL(15,2) NOT NULL,
                        bobot DECIMAL(6,3) NOT NULL DEFAULT 1.000,
                        pkb DECIMAL(15,2) NOT NULL,
                        swdkllj DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        biaya_admin DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        total_denda DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        total_tagihan DECIMAL(15,2) NOT NULL,
                        status_tagihan ENUM('BELUM_BAYAR', 'LUNAS', 'BATAL') NOT NULL DEFAULT 'BELUM_BAYAR',
                        UNIQUE KEY uq_tagihan_op_tahun (no_polisi, tahun_pajak),
                        FOREIGN KEY (no_polisi) REFERENCES objek_pajak (no_polisi) ON UPDATE CASCADE,
                        FOREIGN KEY (id_tarif) REFERENCES tarif_pajak (id_tarif) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS denda (
                        id_denda INT AUTO_INCREMENT PRIMARY KEY,
                        nomor_tagihan VARCHAR(35) NOT NULL,
                        persentase_denda DECIMAL(6,4) NOT NULL DEFAULT 0.0000,
                        nominal_denda DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        tanggal_jatuh_tempo DATE NOT NULL,
                        status_denda ENUM('AKTIF', 'DIBAYAR', 'DIHAPUS') NOT NULL DEFAULT 'AKTIF',
                        FOREIGN KEY (nomor_tagihan) REFERENCES tagihan (nomor_tagihan) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS pembayaran (
                        kode_pembayaran VARCHAR(35) NOT NULL PRIMARY KEY,
                        nomor_tagihan VARCHAR(35) NOT NULL,
                        kode_nip VARCHAR(25) NOT NULL,
                        kode_metode VARCHAR(15) NOT NULL,
                        tanggal_bayar DATETIME NOT NULL,
                        jumlah_bayar DECIMAL(15,2) NOT NULL,
                        nomor_referensi_bank VARCHAR(60),
                        status_pembayaran ENUM('BERHASIL', 'PENDING', 'BATAL') NOT NULL DEFAULT 'BERHASIL',
                        FOREIGN KEY (nomor_tagihan) REFERENCES tagihan (nomor_tagihan) ON UPDATE CASCADE,
                        FOREIGN KEY (kode_nip) REFERENCES petugas (kode_nip) ON UPDATE CASCADE,
                        FOREIGN KEY (kode_metode) REFERENCES metode_pembayaran (kode_metode) ON UPDATE CASCADE
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS kuitansi (
                        nomor_kuitansi VARCHAR(35) NOT NULL PRIMARY KEY,
                        kode_pembayaran VARCHAR(35) NOT NULL UNIQUE,
                        tanggal_cetak DATETIME NOT NULL,
                        nama_penyetor VARCHAR(120) NOT NULL,
                        jumlah_cetak INT NOT NULL DEFAULT 1,
                        FOREIGN KEY (kode_pembayaran) REFERENCES pembayaran (kode_pembayaran) ON UPDATE CASCADE
                    )
                    """
    };

    public static void initDatabase() throws SQLException {
        try (Connection conn = DriverManager.getConnection(BASE_URL, USER, PASSWORD);
                Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS perpajakan CHARACTER SET utf8mb4");
        }
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement st = conn.createStatement()) {
            for (int i = 0; i < TABEL.length; i++) {
                st.executeUpdate(TABEL[i]);
            }
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}