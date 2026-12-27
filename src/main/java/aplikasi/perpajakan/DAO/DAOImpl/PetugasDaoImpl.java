package aplikasi.perpajakan.DAO.DAOImpl;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import aplikasi.perpajakan.DAO.PetugasDao;
import aplikasi.perpajakan.Model.Petugas;
import aplikasi.perpajakan.Util.PasswordUtil;
import aplikasi.perpajakan.Database.DatabaseConnection;

public class PetugasDaoImpl implements PetugasDao {
    @Override
    public void insert(Petugas p) throws SQLException {
        String sql = """
                INSERT INTO petugas (kode_nip, nama_petugas, username, password, role, status_aktif) VALUES (?, ?, ?, ?, ?, ?)
                """;

        String passwordHash = PasswordUtil.hash(p.getPassword());

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getKodeNip());
            ps.setString(2, p.getNamaPetugas());
            ps.setString(3, p.getUsername());
            ps.setString(4, passwordHash);
            ps.setString(5, p.getRole());
            ps.setByte(6, p.getStatusAktif());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Petugas> findAll() throws SQLException {
        List<Petugas> isiData = new ArrayList<>();
        String sql = """
                SELECT kode_nip, nama_petugas, username, password, role, status_aktif FROM petugas ORDER BY kode_nip
                """;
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
    public Petugas findByUsername(String username) throws SQLException {
        String sql = """
                SELECT kode_nip, nama_petugas, username, password, role, status_aktif FROM petugas WHERE username = ?
                """;
        ;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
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
        String sql = """
                UPDATE petugas SET kode_nip = ?, nama_petugas = ?,
                password = ?, role = ?, status_aktif = ? WHERE username = ?
                """;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getKodeNip());
            ps.setString(2, p.getNamaPetugas());
            ps.setString(3, p.getPassword());
            ps.setString(4, p.getRole());
            ps.setByte(5, p.getStatusAktif());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("Username Dengan " + p.getUsername() + " Tidak Di Temukan");
            }
        }
    }

    @Override
    public void delete(String username) throws SQLException {
        String sql = """
                DELETE FROM petugas WHERE username = ?
                """;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("Username Dengan " + username + " Tidak Di Temukan");
            }
        }
    }

    private Petugas buatPetugas(ResultSet rs) throws SQLException {
        return new Petugas(
                rs.getString("kode_nip"),
                rs.getString("nama_petugas"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getByte("status_aktif"));
    }

}
