package com.example.demo4.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {
    @FXML
    private Button personsMngBtn;
    @FXML
    private Button carPartsMngBtn;

    @FXML
    void openPersonsMng(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/com/example/demo4/views/Persons-view.fxml"));
        Scene scene = new Scene((Parent)fxmlLoader.load(), (double)1282.0F, (double)690.0F);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Persons Management");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void openCarPartsManagement(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/com/example/demo4/views/CarPart-view.fxml"));
        Scene scene = new Scene((Parent)fxmlLoader.load(), (double)1282.0F, (double)690.0F);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Car Parts Management");
        stage.setScene(scene);
        stage.show();
    }
}
