package aplikasi.perpajakan.Controller;

import aplikasi.perpajakan.App;
import java.io.IOException;
import javafx.fxml.FXML;

/**
 * Controller untuk tampilan sekunder aplikasi.
 */
public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}
