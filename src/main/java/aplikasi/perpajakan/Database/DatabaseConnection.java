package aplikasi.perpajakan.Database;

import java.sql.*;

public class DatabaseConnection {
    private static final String BaseUrl = "jdbc:mysql://localhost:3306";
    private static final String Url = BaseUrl + "/perpajakan";
    private static final String User = "root";
    private static final String Password = "";

    private static final String[] TABEL = {
            """
                    CREATE TABLE IF NOT EXISTS wajib_pajak (
                        id_wp INT AUTO_INCREMENT PRIMARY KEY,
                        npwp_nik VARCHAR(25) NOT NULL UNIQUE,
                        nama_wp VARCHAR(120) NOT NULL,
                        jenis_wp ENUM('PERORANGAN', 'BADAN') NOT NULL,
                        nama_penanggung_jawab VARCHAR(120),
                        alamat TEXT NOT NULL,
                        no_telepon VARCHAR(20),
                        email VARCHAR(100),
                        status_aktif TINYINT(1) DEFAULT 1,
                        tanggal_buat TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS jenis_pajak (
                        id_jp INT AUTO_INCREMENT PRIMARY KEY,
                        kode_jenis VARCHAR(15) NOT NULL UNIQUE,
                        nama_jp VARCHAR(100) NOT NULL,
                        deskripsi TEXT,
                        status_aktif TINYINT(1) DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS petugas (
                        id_petugas INT AUTO_INCREMENT PRIMARY KEY,
                        nip_kode VARCHAR(25) NOT NULL UNIQUE,
                        nama_petugas VARCHAR(100) NOT NULL,
                        username VARCHAR(50) NOT NULL UNIQUE,
                        password_hash VARCHAR(255) NOT NULL,
                        role ENUM('ADMIN', 'OPERATOR', 'KASIR') NOT NULL,
                        status_aktif TINYINT(1) DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS metode_pembayaran (
                        id_metode INT AUTO_INCREMENT PRIMARY KEY,
                        kode_metode VARCHAR(15) NOT NULL UNIQUE,
                        nama_metode VARCHAR(60) NOT NULL,
                        keterangan VARCHAR(150),
                        status_aktif TINYINT(1) DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS wilayah (
                        id_wilayah INT AUTO_INCREMENT PRIMARY KEY,
                        kode_wilayah VARCHAR(20) NOT NULL UNIQUE,
                        nama_samsat VARCHAR(100) NOT NULL,
                        kabupaten_kota VARCHAR(80) NOT NULL,
                        status_aktif TINYINT(1) DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS jenis_kendaraan (
                        id_jk INT AUTO_INCREMENT PRIMARY KEY,
                        kode_jk VARCHAR(15) NOT NULL UNIQUE,
                        nama_jk VARCHAR(60) NOT NULL,
                        bobot DECIMAL(5,2) NOT NULL DEFAULT 1.00,
                        status_aktif TINYINT(1) DEFAULT 1
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS njkb (
                        id_njkb INT AUTO_INCREMENT PRIMARY KEY,
                        id_jk INT NOT NULL,
                        merek VARCHAR(60) NOT NULL,
                        tipe VARCHAR(80) NOT NULL,
                        tahun_pembuatan SMALLINT NOT NULL,
                        kapasitas_cc INT NOT NULL,
                        nilai_njkb DECIMAL(15,2) NOT NULL,
                        status_aktif TINYINT(1) DEFAULT 1,
                        UNIQUE KEY uq_njkb (merek, tipe, tahun_pembuatan),
                        FOREIGN KEY (id_jk) REFERENCES jenis_kendaraan (id_jk)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS tarif_pajak (
                        id_tarif INT AUTO_INCREMENT PRIMARY KEY,
                        id_jp INT NOT NULL,
                        id_jk INT NOT NULL,
                        nama_tarif VARCHAR(100) NOT NULL,
                        persentase_pkb DECIMAL(5,2) NOT NULL DEFAULT 0.00,
                        nominal_swdkllj DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        biaya_admin DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        persentase_denda_bulanan DECIMAL(5,2) NOT NULL DEFAULT 0.00,
                        maksimal_bulan_denda INT NOT NULL DEFAULT 24,
                        kepemilikan_ke INT NOT NULL DEFAULT 1,
                        tahun_berlaku SMALLINT NOT NULL,
                        status_aktif TINYINT(1) DEFAULT 1,
                        FOREIGN KEY (id_jp) REFERENCES jenis_pajak (id_jp),
                        FOREIGN KEY (id_jk) REFERENCES jenis_kendaraan (id_jk)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS objek_pajak (
                        id_op INT AUTO_INCREMENT PRIMARY KEY,
                        no_polisi VARCHAR(12) NOT NULL UNIQUE,
                        id_wp INT NOT NULL,
                        id_jp INT NOT NULL,
                        id_wilayah INT NOT NULL,
                        id_njkb INT NOT NULL,
                        no_rangka VARCHAR(30) NOT NULL UNIQUE,
                        no_mesin VARCHAR(30) NOT NULL UNIQUE,
                        warna VARCHAR(30),
                        kepemilikan_ke INT NOT NULL DEFAULT 1,
                        status_objek ENUM('AKTIF', 'NONAKTIF', 'DIJUAL', 'HILANG') DEFAULT 'AKTIF',
                        FOREIGN KEY (id_wp) REFERENCES wajib_pajak (id_wp),
                        FOREIGN KEY (id_jp) REFERENCES jenis_pajak (id_jp),
                        FOREIGN KEY (id_wilayah) REFERENCES wilayah (id_wilayah),
                        FOREIGN KEY (id_njkb) REFERENCES njkb (id_njkb)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS tagihan (
                        id_tagihan INT AUTO_INCREMENT PRIMARY KEY,
                        nomor_tagihan VARCHAR(35) NOT NULL UNIQUE,
                        id_op INT NOT NULL,
                        id_tarif INT NOT NULL,
                        tahun_pajak SMALLINT NOT NULL,
                        tanggal_terbit DATE NOT NULL,
                        tanggal_jatuh_tempo DATE NOT NULL,
                        nilai_njkb DECIMAL(15,2) NOT NULL,
                        bobot DECIMAL(5,2) NOT NULL DEFAULT 1.00,
                        pkb DECIMAL(15,2) NOT NULL,
                        swdkllj DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        biaya_admin DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        total_denda DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        total_tagihan DECIMAL(15,2) NOT NULL,
                        status_tagihan ENUM('BELUM_BAYAR', 'LUNAS', 'BATAL') NOT NULL DEFAULT 'BELUM_BAYAR',
                        UNIQUE KEY uq_tagihan_op_tahun (id_op, tahun_pajak),
                        FOREIGN KEY (id_op) REFERENCES objek_pajak (id_op),
                        FOREIGN KEY (id_tarif) REFERENCES tarif_pajak (id_tarif)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS denda (
                        id_denda INT AUTO_INCREMENT PRIMARY KEY,
                        id_tagihan INT NOT NULL,
                        jumlah_bulan_telat INT NOT NULL DEFAULT 0,
                        persentase_denda DECIMAL(5,2) NOT NULL DEFAULT 0.00,
                        nominal_denda DECIMAL(15,2) NOT NULL DEFAULT 0.00,
                        tanggal_dihitung DATE NOT NULL,
                        status_denda ENUM('AKTIF', 'DIBAYAR', 'DIHAPUS') DEFAULT 'AKTIF',
                        FOREIGN KEY (id_tagihan) REFERENCES tagihan (id_tagihan)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS pembayaran (
                        id_pembayaran INT AUTO_INCREMENT PRIMARY KEY,
                        kode_pembayaran VARCHAR(35) NOT NULL UNIQUE,
                        id_tagihan INT NOT NULL,
                        id_petugas INT NOT NULL,
                        id_metode INT NOT NULL,
                        tanggal_bayar DATETIME NOT NULL,
                        jumlah_bayar DECIMAL(15,2) NOT NULL,
                        nomor_referensi_bank VARCHAR(60),
                        status_pembayaran ENUM('BERHASIL', 'PENDING', 'BATAL') DEFAULT 'BERHASIL',
                        FOREIGN KEY (id_tagihan) REFERENCES tagihan (id_tagihan),
                        FOREIGN KEY (id_petugas) REFERENCES petugas (id_petugas),
                        FOREIGN KEY (id_metode) REFERENCES metode_pembayaran (id_metode)
                    )
                    """,

            """
                    CREATE TABLE IF NOT EXISTS kuitansi (
                        id_kuitansi INT AUTO_INCREMENT PRIMARY KEY,
                        nomor_kuitansi VARCHAR(35) NOT NULL UNIQUE,
                        id_pembayaran INT NOT NULL UNIQUE,
                        tanggal_cetak DATETIME NOT NULL,
                        nama_penyetor VARCHAR(120) NOT NULL,
                        jumlah_cetak INT DEFAULT 1,
                        FOREIGN KEY (id_pembayaran) REFERENCES pembayaran (id_pembayaran)
                    )
                    """
    };

    public static void iniDatabase() throws SQLException {
        try (Connection conn = DriverManager.getConnection(BaseUrl, User, Password);
                Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS perpajakan CHARACTER SET utf8mb4");
        }
        try (Connection conn = DriverManager.getConnection(Url, User, Password);
                Statement st = conn.createStatement()) {
            for (int i = 0; i < TABEL.length; i++) {
                st.executeUpdate(TABEL[i]);
            }
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(Url, User, Password);
    }
}
