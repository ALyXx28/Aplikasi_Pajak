package aplikasi.perpajakan.Controller;

import aplikasi.perpajakan.App;
import aplikasi.perpajakan.DAO.PetugasDao;
import aplikasi.perpajakan.DAO.DAOImpl.PetugasDaoImpl;
import aplikasi.perpajakan.Model.Petugas;
import aplikasi.perpajakan.Util.PasswordUtil;
import aplikasi.perpajakan.Util.Session;
import java.io.IOException;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Controller untuk tampilan utama aplikasi.
 */
public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label pesanLabel;

    private final PetugasDao petugasDao = new PetugasDaoImpl();

    @FXML
    private void login() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            pesanLabel.setText("Username Wajib Diisi!");
            return;
        }

        try {
            Petugas petugas = petugasDao.findByUsername(username);

            if (petugas == null || petugas.getStatusAktif() != 1
                    || !PasswordUtil.verify(password, petugas.getPassword())) {
                pesanLabel.setText("Username Atau Password Salah!");
                return;
            }
            Session.mulai(petugas);
            App.setRoot("Dashboard");
        } catch (SQLException | IOException e) {
            pesanLabel.setText("Gagal Login: " + e.getMessage());
        }
    }
}
