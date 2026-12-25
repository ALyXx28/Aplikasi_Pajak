
package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.WilayahDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.Wilayah;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WilayahDaoImpl implements WilayahDao {

    @Override
    public void insert(Wilayah wilayah) throws SQLException {
        String sql = """
                INSERT INTO wilayah
                (kode_wilayah, nama_samsat, kabupaten_kota, status_aktif)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, wilayah.getKodeWilayah());
            ps.setString(2, wilayah.getNamaSamsat());
            ps.setString(3, wilayah.getKabupatenKota());
            ps.setByte(4, wilayah.getStatusAktif());

            ps.executeUpdate();
        }
    }

    @Override
    public List<Wilayah> findAll() throws SQLException {
        List<Wilayah> daftarWilayah = new ArrayList<>();

        String sql = """
                SELECT kode_wilayah, nama_samsat,
                kabupaten_kota, status_aktif FROM wilayah
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftarWilayah.add(buatWilayah(rs));
            }
        }

        return daftarWilayah;
    }

    @Override
    public Wilayah findByKodeWilayah(String kodeWilayah) throws SQLException {
        String sql = """
                SELECT kode_wilayah, nama_samsat,
                kabupaten_kota, status_aktif
                FROM wilayah WHERE kode_wilayah = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeWilayah);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatWilayah(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Wilayah wilayah) throws SQLException {
        String sql = """
                UPDATE wilayah SET nama_samsat = ?,
                kabupaten_kota = ?, status_aktif = ?
                WHERE kode_wilayah = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, wilayah.getNamaSamsat());
            ps.setString(2, wilayah.getKabupatenKota());
            ps.setByte(3, wilayah.getStatusAktif());
            ps.setString(4, wilayah.getKodeWilayah());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(String kodeWilayah) throws SQLException {
        String sql = """
                DELETE FROM wilayah WHERE kode_wilayah = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeWilayah);
            ps.executeUpdate();
        }
    }

    private Wilayah buatWilayah(ResultSet rs) throws SQLException {
        return new Wilayah(
                rs.getString("kode_wilayah"),
                rs.getString("nama_samsat"),
                rs.getString("kabupaten_kota"),
                rs.getByte("status_aktif"));
    }
}
