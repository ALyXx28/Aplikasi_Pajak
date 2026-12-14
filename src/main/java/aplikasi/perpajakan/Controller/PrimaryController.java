package aplikasi.perpajakan.Controller;

import aplikasi.perpajakan.App;
import aplikasi.perpajakan.SystemInfo;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller untuk tampilan utama aplikasi.
 */
public class PrimaryController {

    @FXML
    private Label infoLabel;

    @FXML
    private void initialize() {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();
        infoLabel.setText("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
    }

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
