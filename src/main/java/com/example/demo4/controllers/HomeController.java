package com.example.demo4.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {
    @FXML
    private Button carPartsMngBtn;

    @FXML
    private Button ordersMngBtn;

    @FXML
    void openCarPartsMng(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/demo4/views/CarPart-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1282, 690);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Car Part Management");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void openOrdersMng(ActionEvent event) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/demo4/views/Order-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 690);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Order Management");
        stage.setScene(scene);
        stage.show();
    }
}