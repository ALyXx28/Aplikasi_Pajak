package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.WajibPajakDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.WajibPajak;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class WajibPajakDaoImpl implements WajibPajakDao {

    @Override
    public void insert(WajibPajak wp) throws SQLException {
        if (wp == null) {
            throw new IllegalArgumentException("Wajib pajak tidak boleh kosong!");
        }

        String sql = """
                INSERT INTO wajib_pajak
                    (npwp_nik, nama_wp, jenis_wp, nama_penanggung_jawab, alamat, no_telepon, email, status_aktif)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, wp.getNpwpNik());
            ps.setString(2, wp.getNamaWp());
            ps.setString(3, wp.getJenisWp());
            ps.setString(4, wp.getNamaPenanggungJawab());
            ps.setString(5, wp.getAlamat());
            ps.setString(6, wp.getNoTelepon());
            ps.setString(7, wp.getEmail());
            ps.setByte(8, wp.getStatusAktif());
            ps.executeUpdate();
        }
    }

    @Override
    public List<WajibPajak> findAll() throws SQLException {
        String sql = """
                SELECT npwp_nik, nama_wp, jenis_wp, nama_penanggung_jawab, alamat,
                       no_telepon, email, status_aktif, tanggal_buat
                FROM wajib_pajak ORDER BY npwp_nik
                """;

        List<WajibPajak> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                isiData.add(buatWajibPajak(rs));
            }
        }

        return isiData;
    }

    @Override
    public WajibPajak findByNpwpNik(String npwpNik) throws SQLException {
        if (npwpNik == null || npwpNik.isBlank()) {
            throw new IllegalArgumentException("NPWP/NIK tidak boleh kosong!");
        }

        String sql = """
                SELECT npwp_nik, nama_wp, jenis_wp, nama_penanggung_jawab, alamat,
                       no_telepon, email, status_aktif, tanggal_buat
                FROM wajib_pajak WHERE npwp_nik = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npwpNik.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatWajibPajak(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(WajibPajak wp) throws SQLException {
        if (wp == null) {
            throw new IllegalArgumentException("Wajib pajak tidak boleh kosong!");
        }

        String sql = """
                UPDATE wajib_pajak
                SET nama_wp = ?, jenis_wp = ?, nama_penanggung_jawab = ?, alamat = ?,
                    no_telepon = ?, email = ?, status_aktif = ?
                WHERE npwp_nik = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, wp.getNamaWp());
            ps.setString(2, wp.getJenisWp());
            ps.setString(3, wp.getNamaPenanggungJawab());
            ps.setString(4, wp.getAlamat());
            ps.setString(5, wp.getNoTelepon());
            ps.setString(6, wp.getEmail());
            ps.setByte(7, wp.getStatusAktif());
            ps.setString(8, wp.getNpwpNik());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Wajib pajak dengan NPWP " + wp.getNpwpNik() + " tidak ditemukan");
            }
        }
    }

    @Override
    public void delete(String npwp) throws SQLException {
        if (npwp == null || npwp.isBlank()) {
            throw new IllegalArgumentException("NPWP tidak boleh kosong!");
        }

        String sql = """
                DELETE FROM wajib_pajak WHERE npwp_nik = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npwp.trim());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Wajib pajak dengan NPWP " + npwp.trim() + " tidak ditemukan");
            }
        }
    }

    private WajibPajak buatWajibPajak(ResultSet rs) throws SQLException {
        return new WajibPajak(
                rs.getString("npwp_nik"),
                rs.getString("nama_wp"),
                rs.getString("jenis_wp"),
                rs.getString("nama_penanggung_jawab"),
                rs.getString("alamat"),
                rs.getString("no_telepon"),
                rs.getString("email"),
                rs.getByte("status_aktif"),
                rs.getTimestamp("tanggal_buat"));
    }
}