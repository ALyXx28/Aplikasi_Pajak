module aplikasi.perpajakan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens aplikasi.perpajakan to javafx.fxml;
    opens aplikasi.perpajakan.Controller to javafx.fxml;

    exports aplikasi.perpajakan;
}
