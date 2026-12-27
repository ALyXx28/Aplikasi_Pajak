
package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.MetodePembayaranDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.MetodePembayaran;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

public class MetodePembayaranDaoImpl implements MetodePembayaranDao {

    @Override
    public void insert(MetodePembayaran mp) throws SQLException {

        if (mp == null) {
            throw new IllegalArgumentException(
                    "Data metode pembayaran tidak boleh kosong!");
        }

        String sql = """
                INSERT INTO metode_pembayaran
                (kode_metode, nama_metode, keterangan, status_aktif)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mp.getKodeMetode());
            ps.setString(2, mp.getNamaMetode());
            ps.setString(3, mp.getKeterangan());
            ps.setByte(4, mp.getStatusAktif());

            ps.executeUpdate();
        }
    }

    @Override
    public List<MetodePembayaran> findAll() throws SQLException {

        String sql = """
                SELECT kode_metode, nama_metode, keterangan,
                status_aktif FROM metode_pembayaran
                ORDER BY kode_metode
                """;

        List<MetodePembayaran> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                isiData.add(buatMetodePembayaran(rs));
            }
        }

        return isiData;
    }

    @Override
    public MetodePembayaran findByKodeMetode(String kodeMetode)
            throws SQLException {

        if (kodeMetode == null || kodeMetode.isBlank()) {
            throw new IllegalArgumentException(
                    "Kode metode tidak boleh kosong!");
        }

        String kode = kodeMetode.trim().toUpperCase(Locale.ROOT);
        String sql = """
                SELECT kode_metode, nama_metode, keterangan,
                status_aktif FROM metode_pembayaran
                    WHERE kode_metode = ?
                    """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return buatMetodePembayaran(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(MetodePembayaran mp) throws SQLException {

        if (mp == null) {
            throw new IllegalArgumentException(
                    "Data metode pembayaran tidak boleh kosong!");
        }

        String sql = """
                UPDATE metode_pembayaran SET
                        nama_metode = ?, keterangan = ?, status_aktif = ?
                        WHERE kode_metode = ?""";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mp.getNamaMetode());
            ps.setString(2, mp.getKeterangan());
            ps.setByte(3, mp.getStatusAktif());
            ps.setString(4, mp.getKodeMetode());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                        "Metode pembayaran dengan kode "
                                + mp.getKodeMetode()
                                + " tidak ditemukan");
            }
        }
    }

    @Override
    public void delete(String kodeMetode) throws SQLException {
        if (kodeMetode == null || kodeMetode.isBlank()) {
            throw new IllegalArgumentException(
                    "Kode metode tidak boleh kosong!");
        }

        String kode = kodeMetode.trim().toUpperCase(Locale.ROOT);
        String sql = """
                DELETE FROM metode_pembayaran
                        WHERE kode_metode = ?
                        """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                        "Metode pembayaran dengan kode "
                                + kode
                                + " tidak ditemukan");
            }
        }
    }

    private MetodePembayaran buatMetodePembayaran(ResultSet rs)
            throws SQLException {

        return new MetodePembayaran(
                rs.getString("kode_metode"),
                rs.getString("nama_metode"),
                rs.getString("keterangan"),
                rs.getByte("status_aktif"));
    }
}
