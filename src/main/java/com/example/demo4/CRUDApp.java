package com.example.demo4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CRUDApp extends Application {
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/com/example/demo4/views/Login-view.fxml"));
        Scene scene = new Scene((Parent)fxmlLoader.load(), (double)400.0F, (double)450.0F);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Login - System Management");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
