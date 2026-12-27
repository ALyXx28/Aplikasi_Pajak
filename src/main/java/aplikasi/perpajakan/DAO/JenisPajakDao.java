package aplikasi.perpajakan.DAO;

import java.sql.*;
import aplikasi.perpajakan.Model.JenisPajak;
import java.util.List;

public interface JenisPajakDao {
    void insert(JenisPajak jp) throws SQLException;

    List<JenisPajak> findAll() throws SQLException;

    JenisPajak findByKodeJenis(String kodeJenis) throws SQLException;

    void update(JenisPajak jp) throws SQLException;

    void delete(String kodeJenis) throws SQLException;

}
