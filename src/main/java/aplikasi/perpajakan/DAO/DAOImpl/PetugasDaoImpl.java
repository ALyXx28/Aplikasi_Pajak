
package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.PetugasDao;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.Petugas;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class PetugasDaoImpl implements PetugasDao {

    @Override
    public void insert(Petugas p) throws SQLException {

        if (p == null) {
            throw new IllegalArgumentException(
                "Data petugas tidak boleh kosong!"
            );
        }

        String sql = "INSERT INTO petugas "
                + "(kode_nip, nama_petugas, username, password, role, status_aktif) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getKodeNip());
            ps.setString(2, p.getNamaPetugas());
            ps.setString(3, p.getUsername());
            ps.setString(4, p.getPassword());
            ps.setString(5, p.getRole());
            ps.setByte(6, p.getStatusAktif());

            ps.executeUpdate();
        }
    }

    @Override
    public List<Petugas> findAll() throws SQLException {

        String sql = "SELECT kode_nip, nama_petugas, username, "
                + "password, role, status_aktif "
                + "FROM petugas ORDER BY kode_nip";

        List<Petugas> isiData = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                isiData.add(buatPetugas(rs));
            }
        }

        return isiData;
    }

    @Override
    public Petugas findByKodeNip(String kodeNip)
            throws SQLException {

        if (kodeNip == null || kodeNip.isBlank()) {
            throw new IllegalArgumentException(
                "Kode NIP tidak boleh kosong!"
            );
        }

        String sql = "SELECT kode_nip, nama_petugas, username, "
                + "password, role, status_aktif "
                + "FROM petugas WHERE kode_nip = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeNip);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return buatPetugas(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void update(Petugas p) throws SQLException {

        if (p == null) {
            throw new IllegalArgumentException(
                "Data petugas tidak boleh kosong!"
            );
        }

        String sql = "UPDATE petugas SET "
                + "nama_petugas = ?, username = ?, password = ?, "
                + "role = ?, status_aktif = ? "
                + "WHERE kode_nip = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaPetugas());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getPassword());
            ps.setString(4, p.getRole());
            ps.setByte(5, p.getStatusAktif());
            ps.setString(6, p.getKodeNip());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                    "Petugas dengan kode NIP "
                    + p.getKodeNip()
                    + " tidak ditemukan"
                );
            }
        }
    }

    @Override
    public void delete(String kodeNip) throws SQLException {

        String sql = "DELETE FROM petugas WHERE kode_nip = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeNip);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException(
                    "Petugas dengan kode NIP "
                    + kodeNip
                    + " tidak ditemukan"
                );
            }
        }
    }

    private Petugas buatPetugas(ResultSet rs)
            throws SQLException {

        return new Petugas(
                rs.getString("kode_nip"),
                rs.getString("nama_petugas"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getByte("status_aktif")
        );
    }
}
