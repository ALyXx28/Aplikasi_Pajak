package aplikasi.perpajakan;

import aplikasi.perpajakan.DAO.PetugasDao;
import aplikasi.perpajakan.DAO.DAOImpl.PetugasDaoImpl;
import aplikasi.perpajakan.Database.DatabaseConnection;
import aplikasi.perpajakan.Model.Petugas;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static String dbErrorMessage;

    @Override
    public void init() {
        try {
            DatabaseConnection.initDatabase();
            PetugasDao petugasDao = new PetugasDaoImpl();
            if (petugasDao.findAll().isEmpty()) {
                petugasDao.insert(new Petugas("ADM001", "Administrator", "admin", "admin123", "ADMIN"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            dbErrorMessage = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("Login"), 640, 480);
        stage.setTitle("Aplikasi Perpajakan");
        stage.setScene(scene);
        stage.show();

        if (dbErrorMessage != null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Kesalahan Database");
            alert.setHeaderText("Gagal menghubungkan atau menginisialisasi database");
            alert.setContentText(dbErrorMessage);
            alert.initOwner(stage);
            alert.showAndWait();
        }
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        var resource = App.class.getResource("View/" + fxml + ".fxml");
        if (resource == null) {
            throw new IOException("File FXML tidak ditemukan: " + "View/" + fxml + ".fxml");
        }
        FXMLLoader fxmlLoader = new FXMLLoader(resource);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}