
package aplikasi.perpajakan.DAO;

import aplikasi.perpajakan.Model.JenisKendaraan;
import java.sql.SQLException;
import java.util.List;

public interface JenisKendaraanDao {

    
    void insert(JenisKendaraan jenisKendaraan) throws SQLException;

    
    List<JenisKendaraan> findAll() throws SQLException;

    
    JenisKendaraan findByKodeJk(String kodeJk) throws SQLException;

    
    boolean update(JenisKendaraan jenisKendaraan) throws SQLException;

    
    boolean delete(String kodeJk) throws SQLException;
}
