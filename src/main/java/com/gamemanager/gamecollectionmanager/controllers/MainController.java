package com.gamemanager.gamecollectionmanager.controllers;

import com.gamemanager.gamecollectionmanager.HelloApplication;
import com.gamemanager.gamecollectionmanager.services.AuthenticationService;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane contentArea;

    private AuthenticationService authService = new AuthenticationService();

    @FXML
    public void initialize() {
        // Load default view or welcome message

        // Auto-seed data disabled to verify isolation
        // com.gamemanager.gamecollectionmanager.services.DataSeeder.seedData();

        // Set default view to Statistics (Dashboard)
        showStatistics();
    }

    @FXML
    private void showCollection() {
        loadViewWithFilter("ALL", "My Collection");
    }

    @FXML
    private void showBacklog() {
        loadViewWithFilter("BACKLOG", "Backlog");
    }

    @FXML
    private void showWishlist() {
        loadViewWithFilter("WISHLIST", "Wishlist");
    }

    private void loadViewWithFilter(String filterMode, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("GameCollectionView.fxml"));
            javafx.scene.Parent view = loader.load(); // Load to variable first

            GameCollectionController controller = loader.getController();
            controller.setFilterMode(filterMode);

            setViewWithAnimation(view);

        } catch (IOException e) {
            e.printStackTrace();
            contentArea.setCenter(new Label("Error loading view: " + e.getMessage()));
        }
    }

    @FXML
    private void showStatistics() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("StatisticsView.fxml"));
            setViewWithAnimation(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
            contentArea.setCenter(new Label("Error loading statistics: " + e.getMessage()));
        }
    }

    private void setViewWithAnimation(javafx.scene.Node node) {
        contentArea.setCenter(node);
        javafx.animation.FadeTransition ft = new javafx.animation.FadeTransition(javafx.util.Duration.millis(400),
                node);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();
    }

    @FXML
    private void logout() throws IOException {
        authService.logout();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600); // Smaller size for login
        Stage stage = (Stage) contentArea.getScene().getWindow();

        scene.getStylesheets().add(HelloApplication.class.getResource("styles.css").toExternalForm());

        stage.setScene(scene);
        stage.centerOnScreen();
    }
}
