package com.gamemanager.gamecollectionmanager.controllers;

import com.gamemanager.gamecollectionmanager.HelloApplication;
import com.gamemanager.gamecollectionmanager.services.AuthenticationService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private AuthenticationService authService;

    public LoginController() {
        this.authService = new AuthenticationService();
    }

    @FXML
    protected void onLoginButtonClick() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter both username and password.");
            return;
        }

        try {
            authService.login(username, password);
            // Navigate to Main View
            navigateToMain();
        } catch (Exception e) {
            errorLabel.setText(e.getMessage());
        }
    }

    @FXML
    protected void onRegisterLinkClick() {
        // Minimal registration for now: Just register with the entered creds if they
        // don't exist
        // Or more formally, navigate to specific register view.
        // For simplicity in this step, let's try to register the user directly if they
        // click "Register" link
        // assuming they filled the fields.

        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("enter username/pass to register");
            return;
        }

        try {
            authService.register(username, password, "test@example.com"); // default email for quick test
            errorLabel.setText("Registration successful! Please login.");
        } catch (Exception e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private void navigateToMain() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MainLayout.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 800);
        Stage stage = (Stage) usernameField.getScene().getWindow();

        // Load CSS
        scene.getStylesheets().add(HelloApplication.class.getResource("styles.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Game Collection Manager");
        stage.centerOnScreen();
    }
}
