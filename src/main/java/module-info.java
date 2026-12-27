module aplikasi.perpajakan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires bcrypt;

    opens aplikasi.perpajakan to javafx.fxml;
    opens aplikasi.perpajakan.Controller to javafx.fxml;
    opens aplikasi.perpajakan.Model to javafx.base;

    exports aplikasi.perpajakan;
}
