package com.example.project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {

    @FXML
    private Button personsMngBtn;

    @FXML
    void openPersonsMng(ActionEvent event) throws Exception{
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/project/views/CarPart-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1282, 690);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Car Part Management");
        stage.setScene(scene);
        stage.show();
    }
}
