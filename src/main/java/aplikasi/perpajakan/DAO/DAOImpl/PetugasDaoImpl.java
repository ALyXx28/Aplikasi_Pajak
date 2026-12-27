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
        if (p == null) {
            throw new IllegalArgumentException("Petugas tidak boleh kosong!");
        }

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
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username tidak boleh kosong!");
        }

        String sql = """
                SELECT kode_nip, nama_petugas, username, password, role, status_aktif FROM petugas WHERE username = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatPetugas(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void update(Petugas p, String passwordBaru) throws SQLException {
        if (p == null) {
            throw new IllegalArgumentException("Petugas tidak boleh kosong!");
        }

        String sql = """
                UPDATE petugas SET nama_petugas = ?,
                password = COALESCE(?, password), role = ?, status_aktif = ? WHERE username = ?
                """;

        String passwordHash = null;
        if (passwordBaru != null && !passwordBaru.isBlank()) {
            if (passwordBaru.length() > 255) {
                throw new IllegalArgumentException("Password Baru Maksimal 255 Karakter!");
            }
            passwordHash = PasswordUtil.hash(passwordBaru);
        }

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNamaPetugas());
            ps.setString(2, passwordHash);
            ps.setString(3, p.getRole());
            ps.setByte(4, p.getStatusAktif());
            ps.setString(5, p.getUsername());

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("Username " + p.getUsername() + " tidak ditemukan");
            }
        }
    }

    @Override
    public void delete(String username) throws SQLException {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username tidak boleh kosong!");
        }

        String user = username.trim();
        String sql = """
                DELETE FROM petugas WHERE username = ?
                """;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user);

            int nilai = ps.executeUpdate();

            if (nilai == 0) {
                throw new SQLException("Username " + user + " tidak ditemukan");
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
