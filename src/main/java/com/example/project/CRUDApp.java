package com.example.project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CRUDApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load Login view first
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/project/views/Login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 450);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Login - Car Parts Management");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}