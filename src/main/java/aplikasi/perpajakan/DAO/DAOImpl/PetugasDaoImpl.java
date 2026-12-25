package aplikasi.perpajakan.DAO.DAOImpl;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import aplikasi.perpajakan.DAO.PetugasDao;
import aplikasi.perpajakan.Model.Petugas;
import aplikasi.perpajakan.Service.PasswordUtil;
import aplikasi.perpajakan.Database.DatabaseConnection;

public class PetugasDaoImpl implements PetugasDao {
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

    public Petugas findByKodeNip(String kode_nip) throws SQLException {
        // String sql = """
        // """;
        return null;
    }

    public void update(Petugas p) throws SQLException {

    }

    public void delete(String kode_nip) throws SQLException {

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
