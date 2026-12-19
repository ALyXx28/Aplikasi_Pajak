package aplikasi.perpajakan.DAO.DAOImpl;

import aplikasi.perpajakan.DAO.JenisPajakDao;
import aplikasi.perpajakan.Model.JenisPajak;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class JenisPajakDaoImpl implements JenisPajakDao {
    @Override
    public void insert(JenisPajak jp) throws SQLException {
        String sql = "INSERT INTO jenis_pajak (kode_jenis, nama_jp, deskripsi, status_aktif)VALUES (?, ?, ?, ?)";

        
    }

    @Override
    public List<JenisPajak> findAll() throws SQLException {
        List<JenisPajak> isiData = new ArrayList<>();

        return isiData;
    }

    @Override
    public JenisPajak findByKodeJenis(String kode_jenis) throws SQLException {
        return null;
    }

    @Override
    public void update(JenisPajak jp) throws SQLException {

    }

    @Override
    public void delete(String kode_jenis) throws SQLException {

    }

    private JenisPajak buatJenisPajak(ResultSet rs) throws SQLException {
        return new JenisPajak(
                rs.getString("kode_jenis"),
                rs.getString("nama_jp"),
                rs.getString("deskripsi"),
                rs.getByte("status_aktif"));
    }
}
