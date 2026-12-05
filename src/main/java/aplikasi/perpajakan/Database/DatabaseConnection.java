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
                keterangan  VARCHAR(150),
                status_aktif TINYINT(1) DEFAULT 1
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS periode_pajak (
                id_periode INT AUTO_INCREMENT PRIMARY KEY,
                kode_periode VARCHAR(20) NOT NULL UNIQUE,
                nama_periode VARCHAR(80) NOT NULL,
                tanggal_mulai DATE NOT NULL,
                tanggal_selesai DATE NOT NULL,
                tanggal_jatuh_tempo DATE NOT NULL,
                status_periode ENUM('AKTIF', 'TUTUP') DEFAULT 'AKTIF'
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS wilayah (
                id_wilayah INT AUTO_INCREMENT PRIMARY KEY,
                kode_wilayah VARCHAR(20) NOT NULL UNIQUE,
                kecamatan VARCHAR(80) NOT NULL,
                kelurahan VARCHAR(80) NOT NULL,
                zona_nilai ENUM('STRATEGIS', 'STANDAR', 'PINGGIRAN') DEFAULT 'STANDAR',
                status_aktif TINYINT(1) DEFAULT 1
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS tarif_pajak (
                id_tarif INT AUTO_INCREMENT PRIMARY KEY,
                id_jp INT NOT NULL,
                id_periode INT NOT NULL,
                nama_tarif VARCHAR(100) NOT NULL,
                jenis_tarif ENUM('PERSEN', 'NOMINAL') NOT NULL,
                persentase_tarif DECIMAL(5,2) DEFAULT 0.00,
                nominal_tetap DECIMAL(15,2) DEFAULT 0.00,
                dasar_pengenaan ENUM('NJOP', 'OMZET', 'LUAS', 'TETAP') NOT NULL,
                status_aktif TINYINT(1) DEFAULT 1,
                FOREIGN KEY (id_jp) REFERENCES jenis_pajak (id_jp),
                FOREIGN KEY (id_periode) REFERENCES periode_pajak (id_periode)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS jenis_denda (
                id_jd INT AUTO_INCREMENT PRIMARY KEY,
                id_jp INT NOT NULL,
                nama_aturan_denda VARCHAR(100) NOT NULL,
                persentase_denda DECIMAL(5,2) DEFAULT 0.00,
                nominal_denda_tetap DECIMAL(15,2) DEFAULT 0.00,
                satuan_waktu ENUM('HARIAN', 'BULANAN', 'SEKALI') NOT NULL,
                maksimal_periode INT DEFAULT 24,
                status_aktif TINYINT(1) DEFAULT 1,
                FOREIGN KEY (id_jp) REFERENCES jenis_pajak (id_jp)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS objek_pajak (
                id_op INT AUTO_INCREMENT PRIMARY KEY,
                nop_kode_objek VARCHAR(30) NOT NULL UNIQUE,
                id_wp INT NOT NULL,
                id_jp INT NOT NULL,
                id_wilayah INT NOT NULL,
                nama_objek VARCHAR(120) NOT NULL,
                alamat_objek TEXT NOT NULL,
                nilai_dasar_pajak DECIMAL(15,2) NOT NULL,
                status_objek ENUM('AKTIF', 'NONAKTIF', 'SENGKETA') DEFAULT 'AKTIF',
                FOREIGN KEY (id_wp) REFERENCES wajib_pajak (id_wp),
                FOREIGN KEY (id_jp) REFERENCES jenis_pajak (id_jp),
                FOREIGN KEY (id_wilayah) REFERENCES wilayah (id_wilayah)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS objek_pajak_wp (
                id_objek_wp INT AUTO_INCREMENT PRIMARY KEY,
                id_op INT NOT NULL,
                id_wp INT NOT NULL,
                peran_kepemilikan ENUM('PEMILIK_LAMA', 'PENYEWA') NOT NULL,
                persentase_hak DECIMAL(5,2) DEFAULT 0.00,
                tanggal_mulai DATE NOT NULL,
                tanggal_selesai DATE,
                FOREIGN KEY (id_op) REFERENCES objek_pajak (id_op),
                FOREIGN KEY (id_wp) REFERENCES wajib_pajak (id_wp)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS tagihan (
                id_tagihan INT AUTO_INCREMENT PRIMARY KEY,
                nomor_tagihan VARCHAR(35) NOT NULL UNIQUE,
                id_op INT NOT NULL,
                id_tarif INT NOT NULL,
                id_periode INT NOT NULL,
                tanggal_terbit DATE NOT NULL,
                tanggal_jatuh_tempo DATE NOT NULL,
                pokok_pajak DECIMAL(15,2) NOT NULL,
                total_denda DECIMAL(15,2) DEFAULT 0.00,
                total_tagihan DECIMAL(15,2) NOT NULL,
                status_tagihan ENUM('BELUM_BAYAR', 'SEBAGIAN', 'LUNAS', 'BATAL') NOT NULL DEFAULT 'BELUM_BAYAR',
                FOREIGN KEY (id_op) REFERENCES objek_pajak (id_op),
                FOREIGN KEY (id_tarif) REFERENCES tarif_pajak (id_tarif),
                FOREIGN KEY (id_periode) REFERENCES periode_pajak (id_periode)

            )
            """,

            """
            CREATE TABLE IF NOT EXISTS detail_tagihan (
                id_dt INT AUTO_INCREMENT PRIMARY KEY,
                id_tagihan INT NOT NULL,
                komponen VARCHAR(100) NOT NULL,
                nilai_dasar DECIMAL(15,2) DEFAULT 0.00,
                pengali_persen DECIMAL(15,2) DEFAULT 0.00,
                subtotal DECIMAL(15,2) DEFAULT 0.00,
                FOREIGN KEY (id_tagihan) REFERENCES tagihan (id_tagihan)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS denda (
                id_denda INT AUTO_INCREMENT PRIMARY KEY,
                id_tagihan INT NOT NULL,
                id_jd INT NOT NULL,
                jumlah_hari_telat INT DEFAULT 0,
                nominal_denda DECIMAL(15,2) DEFAULT 0.00,
                tanggal_dihitung DATE NOT NULL,
                status_denda ENUM('AKTIF', 'DIBAYAR', 'DIHAPUS') DEFAULT 'AKTIF',
                FOREIGN KEY (id_tagihan) REFERENCES tagihan (id_tagihan),
                FOREIGN KEY (id_jd) REFERENCES jenis_denda (id_jd)

            )
            """,

            """
            CREATE TABLE IF NOT EXISTS pembayaran (
                id_pembayaran INT AUTO_INCREMENT PRIMARY KEY,
                kode_pembayaran VARCHAR(35) NOT NULL UNIQUE,
                id_petugas INT NOT NULL,
                id_metode INT NOT NULL,
                tanggal_bayar DATETIME NOT NULL,
                jumlah_bayar DECIMAL(15,2) NOT NULL,
                nomor_referensi_bank VARCHAR(60),
                status_pembayaran ENUM('BERHASIL', 'PENDING', 'BATAL') DEFAULT 'BERHASIL',
                FOREIGN KEY (id_petugas) REFERENCES petugas (id_petugas),
                FOREIGN KEY (id_metode) REFERENCES metode_pembayaran (id_metode)
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS alokasi_pembayaran (
                id_alokasi INT AUTO_INCREMENT PRIMARY KEY,
                id_pembayaran INT NOT NULL,
                id_tagihan INT NOT NULL,
                jenis_alokasi ENUM('POKOK', 'DENDA') NOT NULL,
                nominal_dialokasikan DECIMAL(15,2) NOT NULL,
                keterangan VARCHAR(150),
                FOREIGN KEY (id_pembayaran) REFERENCES pembayaran (id_pembayaran),
                FOREIGN KEY (id_tagihan) REFERENCES tagihan (id_tagihan)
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
            """,

            """
            CREATE TABLE IF NOT EXISTS log_aktivitas (
                id_log INT AUTO_INCREMENT PRIMARY KEY,
                id_petugas INT NULL,
                waktu_aktivitas TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                modul VARCHAR(50) NOT NULL,
                aksi ENUM('INSERT', 'UPDATE', 'DELETE', 'LOGIN', 'LOGIN_GAGAL', 'CETAK') NOT NULL,
                tabel_terkait VARCHAR(50) null,
                id_record_terkait INT NULL,
                deskripsi_aktivitas TEXT NOT NULL,
                FOREIGN KEY (id_petugas) REFERENCES petugas (id_petugas)
            )
            """
    };

    public static void iniDatabase() throws SQLException {
        try(Connection conn = DriverManager.getConnection(BaseUrl, User, Password);
            Statement st = conn.createStatement()) {
                st.executeUpdate("CREATE DATABASE IF NOT EXISTS perpajakan CHARACTER SET utf8mb4");
        }
        try(Connection conn = DriverManager.getConnection(Url, User, Password);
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
