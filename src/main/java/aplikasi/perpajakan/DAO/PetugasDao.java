
package aplikasi.perpajakan.DAO;

import java.sql.SQLException;
import java.util.List;
import aplikasi.perpajakan.Model.Petugas;

public interface PetugasDao {

    void insert(Petugas p) throws SQLException;

    List<Petugas> findAll() throws SQLException;

    Petugas findByUsername(String username) throws SQLException;

    void update(Petugas p, String passwordBaru) throws SQLException;

    void delete(String username) throws SQLException;
}
