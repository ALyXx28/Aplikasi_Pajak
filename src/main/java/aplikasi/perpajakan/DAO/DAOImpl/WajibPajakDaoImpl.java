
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
            throw new IllegalArgumentException(
                "Wajib pajak tidak boleh kosong!"
            );
        }

        String sql = "INSERT INTO wajib_pajak "
                + "(npwp, nama_wp, alamat, status_aktif) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, wp.getNpwpNik());
            ps.setString(2, wp.getNamaWp());
            ps.setString(3, wp.getAlamat());
            ps.setByte(4, wp.getStatusAktif());

            ps.executeUpdate();
        }
    }

    @Override
    public List<WajibPajak> findAll() throws SQLException {

        String sql = "SELECT npwp, nama_wp, alamat, status_aktif "
                + "FROM wajib_pajak ORDER BY npwp";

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
    public WajibPajak findBynpwp(String npwp) throws SQLException {

        if (npwp == null || npwp.isBlank()) {
            throw new IllegalArgumentException(
                "NPWP tidak boleh kosong!"
            );
        }

        String sql = "SELECT npwp, nama_wp, alamat, status_aktif "
                + "FROM wajib_pajak WHERE npwp = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npwp);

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

        String sql = "UPDATE wajib_pajak SET "
                + "nama_wp = ?, alamat = ?, status_aktif = ? "
                + "WHERE npwp = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, wp.getNamaWp());
            ps.setString(2, wp.getAlamat());
            ps.setByte(3, wp.getStatusAktif());
            ps.setString(4, wp.getNpwpNik());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                    "Wajib pajak dengan NPWP "
                    + wp.getNpwpNik()
                    + " tidak ditemukan"
                );
            }
        }
    }

    @Override
    public void delete(String npwp) throws SQLException {

        String sql = "DELETE FROM wajib_pajak WHERE npwp = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npwp);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                    "Wajib pajak dengan NPWP "
                    + npwp
                    + " tidak ditemukan"
                );
            }
        }
    }

    private WajibPajak buatWajibPajak(ResultSet rs)
            throws SQLException {

        WajibPajak wp = new WajibPajak();

        wp.setAlamat(rs.getString("alamat"));
        wp.setNamaWp(rs.getString("nama_wp"));
        wp.setNpwpNik(rs.getString("npwp"));
        wp.setStatusAktif(rs.getByte("status_aktif"));

        return wp;
    }
}
