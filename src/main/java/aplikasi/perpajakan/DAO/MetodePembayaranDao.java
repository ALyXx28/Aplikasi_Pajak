
package aplikasi.perpajakan.DAO;

import java.sql.SQLException;
import java.util.List;
import aplikasi.perpajakan.Model.MetodePembayaran;

public interface MetodePembayaranDao {

    void insert(MetodePembayaran mp) throws SQLException;

    List<MetodePembayaran> findAll() throws SQLException;

    MetodePembayaran findByKodeMetode(String kodeMetode) throws SQLException;

    void update(MetodePembayaran mp) throws SQLException;

    void delete(String kodeMetode) throws SQLException;
}
