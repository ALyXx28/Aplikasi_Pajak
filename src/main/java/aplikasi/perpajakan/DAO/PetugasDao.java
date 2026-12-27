
package aplikasi.perpajakan.DAO;

import java.sql.SQLException;
import java.util.List;
import aplikasi.perpajakan.Model.Petugas;

public interface PetugasDao {

    void insert(Petugas p) throws SQLException;

    List<Petugas> findAll() throws SQLException;

    Petugas findByUsername(String kodeNip) throws SQLException;

    void update(Petugas p) throws SQLException;

    void delete(String kodeNip) throws SQLException;
}
