package aplikasi.perpajakan.Controller;

import aplikasi.perpajakan.App;
import aplikasi.perpajakan.Util.Session;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller untuk tampilan sekunder aplikasi.
 */
public class DashboardController {

    @FXML
    private Label userLabel;

    @FXML
    private void initialize() {
        userLabel.setText("Login sebagai: " + Session.getPetugas());
    }

    @FXML
    private void logout() throws IOException {
        Session.akhir();
        App.setRoot("Login");
    }
}