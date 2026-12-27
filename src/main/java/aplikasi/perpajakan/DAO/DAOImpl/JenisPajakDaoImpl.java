package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.JenisPajakDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.JenisPajak;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

public class JenisPajakDaoImpl implements JenisPajakDao {
    @Override
    public void insert(JenisPajak jp) throws SQLException {
        if (jp == null) {
            throw new IllegalArgumentException("Jenis pajak tidak boleh kosong!");
        }
        String sql = """
                INSERT INTO jenis_pajak (kode_jenis, nama_jp, deskripsi, status_aktif) VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jp.getKodeJenis());
            ps.setString(2, jp.getNamaJp());
            ps.setString(3, jp.getDeskripsi());
            ps.setByte(4, jp.getStatusAktif());
            ps.executeUpdate();
        }
    }

    @Override
    public List<JenisPajak> findAll() throws SQLException {
        String sql = """
                SELECT kode_jenis, nama_jp, deskripsi, status_aktif FROM jenis_pajak ORDER BY kode_jenis
                """;
        List<JenisPajak> isiData = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatJenisPajak(rs));
            }
        }
        return isiData;
    }

    @Override
    public JenisPajak findByKodeJenis(String kodeJenis) throws SQLException {
        if (kodeJenis == null || kodeJenis.isBlank()) {
            throw new IllegalArgumentException("Kode jenis tidak boleh kosong!");
        }
        String kode = kodeJenis.trim().toUpperCase(Locale.ROOT);
        String sql = """
                SELECT kode_jenis, nama_jp, deskripsi, status_aktif FROM jenis_pajak WHERE kode_jenis = ?""";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rd = ps.executeQuery()) {
                if (rd.next()) {
                    return buatJenisPajak(rd);
                }
            }
        }
        return null;
    }

    @Override
    public void update(JenisPajak jp) throws SQLException {
        if (jp == null) {
            throw new IllegalArgumentException("Jenis pajak tidak boleh kosong!");
        }
        String sql = """
                UPDATE jenis_pajak SET nama_jp = ?, deskripsi = ?, status_aktif = ? WHERE kode_jenis = ?""";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, jp.getNamaJp());
            ps.setString(2, jp.getDeskripsi());
            ps.setByte(3, jp.getStatusAktif());
            ps.setString(4, jp.getKodeJenis());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("jenis pajak dengan kode jenis " + jp.getKodeJenis() + " tidak ditemukan");
            }
        }
    }

    @Override
    public void delete(String kodeJenis) throws SQLException {
        if (kodeJenis == null || kodeJenis.isBlank()) {
            throw new IllegalArgumentException("Kode jenis tidak boleh kosong!");
        }
        String kode = kodeJenis.trim().toUpperCase(Locale.ROOT);
        String sql = """
                DELETE FROM jenis_pajak WHERE kode_jenis = ?
                """;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("jenis pajak dengan kode jenis " + kode + " tidak ditemukan");
            }
        }
    }

    private JenisPajak buatJenisPajak(ResultSet rs) throws SQLException {
        return new JenisPajak(
                rs.getString("kode_jenis"),
                rs.getString("nama_jp"),
                rs.getString("deskripsi"),
                rs.getByte("status_aktif"));
    }
}
