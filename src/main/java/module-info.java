module com.example.demo4final {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demo4final to javafx.fxml;
    exports com.example.demo4final;
    exports com.example.demo4final.controllers;
    opens com.example.demo4final.controllers to javafx.fxml;
    opens com.example.demo4final.models to javafx.base;
}