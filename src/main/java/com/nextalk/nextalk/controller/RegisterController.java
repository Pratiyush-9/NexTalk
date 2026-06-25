package com.nextalk.nextalk.controller;

import com.nextalk.nextalk.database.UserDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;
    @FXML private Label loginLink;

    @FXML
    public void initialize() {
        loginLink.setOnMouseClicked(e -> openLoginScreen());
    }

    @FXML
    public void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirm = confirmPasswordField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            showError("Please fill in all fields!");
            return;
        }

        if (username.length() < 3) {
            showError("Username must be at least 3 characters!");
            return;
        }

        if (password.length() < 6) {
            showError("Password must be at least 6 characters!");
            return;
        }

        if (!password.equals(confirm)) {
            showError("Passwords do not match!");
            return;
        }

        boolean success = UserDAO.registerUser(username, password);

        if (success) {
            showSuccess("Account created! Please login.");
            // Go back to login after 2 seconds
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                    javafx.application.Platform.runLater(this::openLoginScreen);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        } else {
            showError("Username already taken!");
        }
    }

    private void showError(String msg) {
        messageLabel.setStyle("-fx-text-fill: #EF4444; -fx-font-size: 12px;");
        messageLabel.setText(msg);
    }

    private void showSuccess(String msg) {
        messageLabel.setStyle("-fx-text-fill: #22C55E; -fx-font-size: 12px;");
        messageLabel.setText(msg);
    }

    private void openLoginScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/nextalk/nextalk/login-view.fxml")
            );
            Stage stage = (Stage) loginLink.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 420, 520));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}