
package aplikasi.perpajakan.DAO;

import java.sql.SQLException;
import java.util.List;
import aplikasi.perpajakan.Model.WajibPajak;

public interface WajibPajakDao {

    void insert(WajibPajak wp) throws SQLException;

    List<WajibPajak> findAll() throws SQLException;

    WajibPajak findByNpwpNik(String npwpNik) throws SQLException;

    void update(WajibPajak wp) throws SQLException;

    void delete(String npwp) throws SQLException;
}
