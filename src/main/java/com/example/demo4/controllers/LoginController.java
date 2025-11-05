package com.example.demo4.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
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
        String username = this.usernameFld.getText();
        String password = this.passwordFld.getText();
        if (username.equals("Zeus-Dev") && password.equals("666666")||username.equals("Norman") && password.equals("123456")) {
            FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/com/example/demo4/views/Home-view.fxml"));
            Scene scene = new Scene((Parent)fxmlLoader.load());
            Stage stage = new Stage();
            stage.setResizable(false);
            stage.setTitle("Company Management System ");
            stage.setScene(scene);
            stage.show();
            Stage loginStage = (Stage)this.loginBtn.getScene().getWindow();
            loginStage.close();
        } else {
            this.errorMsg.setText("Invalid username or password!");
            this.passwordFld.clear();
        }

    }
}