
package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.JenisKendaraanDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.JenisKendaraan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JenisKendaraanDaoImpl implements JenisKendaraanDao {

    @Override
    public void insert(JenisKendaraan jenisKendaraan) throws SQLException {

        String sql = """
                    INSERT INTO jenis_kendaraan
                    (kode_jk, nama_jk, bobot, status_aktif)
                    VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jenisKendaraan.getKodeJk());
            ps.setString(2, jenisKendaraan.getNamaJk());
            ps.setBigDecimal(3, jenisKendaraan.getBobot());
            ps.setByte(4, jenisKendaraan.getStatusAktif());

            ps.executeUpdate();
        }
    }

    @Override
    public List<JenisKendaraan> findAll() throws SQLException {

        List<JenisKendaraan> daftar = new ArrayList<>();

        String sql = """
                    SELECT kode_jk, nama_jk, bobot, status_aktif
                    FROM jenis_kendaraan
                    ORDER BY kode_jk
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                JenisKendaraan jk = new JenisKendaraan(
                        rs.getString("kode_jk"),
                        rs.getString("nama_jk"),
                        rs.getBigDecimal("bobot"),
                        rs.getByte("status_aktif"));

                daftar.add(jk);
            }
        }

        return daftar;
    }

    @Override
    public JenisKendaraan findByKodeJk(String kodeJk) throws SQLException {

        String sql = """
                    SELECT kode_jk, nama_jk, bobot, status_aktif
                    FROM jenis_kendaraan
                    WHERE kode_jk = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeJk);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new JenisKendaraan(
                            rs.getString("kode_jk"),
                            rs.getString("nama_jk"),
                            rs.getBigDecimal("bobot"),
                            rs.getByte("status_aktif"));
                }
            }
        }

        return null;
    }

    @Override
    public boolean update(JenisKendaraan jenisKendaraan) throws SQLException {

        String sql = """
                    UPDATE jenis_kendaraan
                    SET nama_jk = ?,
                        bobot = ?,
                        status_aktif = ?
                    WHERE kode_jk = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jenisKendaraan.getNamaJk());
            ps.setBigDecimal(2, jenisKendaraan.getBobot());
            ps.setByte(3, jenisKendaraan.getStatusAktif());
            ps.setString(4, jenisKendaraan.getKodeJk());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String kodeJk) throws SQLException {

        String sql = """
                    DELETE FROM jenis_kendaraan
                    WHERE kode_jk = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeJk);

            return ps.executeUpdate() > 0;
        }
    }
}
