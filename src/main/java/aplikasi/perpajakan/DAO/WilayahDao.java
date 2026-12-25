package aplikasi.perpajakan.DAO;

import java.sql.SQLException;
import java.util.List;
import aplikasi.perpajakan.Model.Wilayah;

public interface WilayahDao {

    void insert(Wilayah wilayah) throws SQLException;

    List<Wilayah> findAll() throws SQLException;

    Wilayah findByKodeWilayah(String kodeWilayah) throws SQLException;

    void update(Wilayah wilayah) throws SQLException;

    void delete(String kodeWilayah) throws SQLException;
}
