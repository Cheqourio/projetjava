package com.gamemanager.gamecollectionmanager.controllers;

import com.gamemanager.gamecollectionmanager.models.Game;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GameAddDialogController {

    @FXML
    private TextField titleField;
    @FXML
    private TextField platformField;
    @FXML
    private TextField genreField;
    @FXML
    private ComboBox<String> statusComboBox;
    @FXML
    private Slider ratingSlider;
    @FXML
    private Label ratingValueLabel;

    private Game resultGame;
    private Stage dialogStage;

    @FXML
    public void initialize() {
        statusComboBox.getItems().addAll("PLAYING", "COMPLETED", "BACKLOG", "WISHLIST");
        statusComboBox.setValue("PLAYING");

        ratingSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            ratingValueLabel.setText(String.valueOf(newVal.intValue()));
        });
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setGame(Game game) {
        this.resultGame = game;
        titleField.setText(game.getTitle());
        platformField.setText(game.getPlatform());
        genreField.setText(game.getGenre());
        statusComboBox.setValue(game.getStatus());
        ratingSlider.setValue(game.getRating());
        ratingValueLabel.setText(String.valueOf(game.getRating()));
    }

    @FXML
    private void onSave() {
        if (isValid()) {
            if (resultGame == null) {
                resultGame = new Game();
            }
            resultGame.setTitle(titleField.getText());
            resultGame.setPlatform(platformField.getText());
            resultGame.setGenre(genreField.getText());
            resultGame.setStatus(statusComboBox.getValue());
            resultGame.setRating((int) ratingSlider.getValue());

            dialogStage.close();
        }
    }

    @FXML
    private void onCancel() {
        dialogStage.close();
    }

    public Game getResultGame() {
        return resultGame;
    }

    private boolean isValid() {
        String errorMessage = "";

        if (titleField.getText() == null || titleField.getText().length() == 0) {
            errorMessage += "No valid title!\n";
        }
        if (platformField.getText() == null || platformField.getText().length() == 0) {
            errorMessage += "No valid platform!\n";
        }

        if (errorMessage.length() == 0) {
            return true;
        } else {
            // Show alert (omitted for brevity, just console or simple check)
            System.out.println(errorMessage);
            return false;
        }
    }
}
