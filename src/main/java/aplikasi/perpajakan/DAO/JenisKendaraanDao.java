
package aplikasi.perpajakan.DAO;

import aplikasi.perpajakan.Model.JenisKendaraan;
import java.sql.SQLException;
import java.util.List;

public interface JenisKendaraanDao {

    
    void insert(JenisKendaraan jenisKendaraan) throws SQLException;

    
    List<JenisKendaraan> findAll() throws SQLException;

    
    JenisKendaraan findByKodeJk(String kodeJk) throws SQLException;

    
    void update(JenisKendaraan jenisKendaraan) throws SQLException;

    
    void delete(String kodeJk) throws SQLException;
}
