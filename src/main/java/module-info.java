module com.example.demo4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.demo4 to javafx.fxml;
    exports com.example.demo4;
    exports com.example.demo4.controllers;
    exports com.example.demo4.models;
    opens com.example.demo4.controllers to javafx.fxml;
}