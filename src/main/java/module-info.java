module com.example.projectfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projectfx to javafx.fxml;
    exports com.example.projectfx;
    exports com.example.projectfx.controller;
    opens com.example.projectfx.controller to javafx.fxml;
    opens com.example.projectfx.models to javafx.base;

}
