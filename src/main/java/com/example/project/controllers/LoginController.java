package com.example.project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameFld;

    @FXML
    private PasswordField passwordFld;

    @FXML
    private Button loginBtn;

    @FXML
    private Text errorMsg;

    @FXML
    void login(ActionEvent event) throws Exception {
        String username = usernameFld.getText();
        String password = passwordFld.getText();

        // Validate credentials
        if (username.equals("Zeus-Dev") && password.equals("666666")) {
            // Login successful - open Home window
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/project/views/Home-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setResizable(false);
            stage.setTitle("Home - Car Parts Management");
            stage.setScene(scene);
            stage.show();

            // Close login window
            Stage loginStage = (Stage) loginBtn.getScene().getWindow();
            loginStage.close();
        } else {
            // Login failed
            errorMsg.setText("Invalid username or password!");
            passwordFld.clear();
        }
    }
}