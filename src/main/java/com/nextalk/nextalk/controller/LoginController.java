package com.nextalk.nextalk.controller;

import com.nextalk.nextalk.database.UserDAO;
import com.nextalk.nextalk.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Label registerLink;

    @FXML
    public void initialize() {
        registerLink.setOnMouseClicked(e -> openRegisterScreen());
    }

    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in all fields!");
            return;
        }

        User user = UserDAO.loginUser(username, password);

        if (user != null) {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/nextalk/nextalk/chat-view.fxml")
                );
                Stage stage = (Stage) usernameField.getScene().getWindow();
                Scene scene = new Scene(loader.load(), 900, 580);
                ChatController chatController = loader.getController();
                chatController.setCurrentUser(user.getUsername());
                stage.setScene(scene);
                stage.setResizable(true);
            } catch (Exception e) {
                errorLabel.setText("Error: " + e.getMessage());
            }
        } else {
            errorLabel.setText("Invalid username or password!");
        }
    }

    private void openRegisterScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/nextalk/nextalk/register-view.fxml")
            );
            Stage stage = (Stage) registerLink.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 420, 550));
        } catch (Exception e) {
            System.out.println("Error opening register screen: " + e.getMessage());
        }
    }
}