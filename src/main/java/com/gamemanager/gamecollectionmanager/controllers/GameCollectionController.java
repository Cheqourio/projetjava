package com.gamemanager.gamecollectionmanager.controllers;

import com.gamemanager.gamecollectionmanager.models.Game;
import com.gamemanager.gamecollectionmanager.services.GameService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;

public class GameCollectionController {

    @FXML
    private TableView<Game> gameTable;

    @FXML
    private TableColumn<Game, String> titleColumn;

    @FXML
    private TableColumn<Game, String> platformColumn;

    @FXML
    private TableColumn<Game, String> genreColumn;

    @FXML
    private TableColumn<Game, String> statusColumn;

    @FXML
    private TableColumn<Game, Integer> ratingColumn;

    @FXML
    private TableColumn<Game, Void> actionsColumn;

    private GameService gameService;
    private ObservableList<Game> gameList;
    private String filterMode = "ALL"; // ALL, BACKLOG, WISHLIST, PLAYING, COMPLETED

    public GameCollectionController() {
        this.gameService = new GameService();
    }

    public void setFilterMode(String mode) {
        this.filterMode = mode;
        loadGames();
    }

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        platformColumn.setCellValueFactory(new PropertyValueFactory<>("platform"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));

        addButtonToTable();

        loadGames();
    }

    private void addButtonToTable() {
        javafx.util.Callback<TableColumn<Game, Void>, javafx.scene.control.TableCell<Game, Void>> cellFactory = new javafx.util.Callback<>() {
            @Override
            public javafx.scene.control.TableCell<Game, Void> call(final TableColumn<Game, Void> param) {
                final javafx.scene.control.TableCell<Game, Void> cell = new javafx.scene.control.TableCell<>() {

                    private final javafx.scene.control.Button editBtn = new javafx.scene.control.Button("Edit");
                    private final javafx.scene.control.Button deleteBtn = new javafx.scene.control.Button("Delete");
                    private final javafx.scene.layout.HBox pane = new javafx.scene.layout.HBox(editBtn, deleteBtn);

                    {
                        pane.setSpacing(10);
                        editBtn.setStyle("-fx-background-color: #89b4fa; -fx-text-fill: #1e1e2e; -fx-font-size: 10px;");
                        deleteBtn.setStyle(
                                "-fx-background-color: #f38ba8; -fx-text-fill: #1e1e2e; -fx-font-size: 10px;");

                        editBtn.setOnAction((event) -> {
                            Game game = getTableView().getItems().get(getIndex());
                            onEditGame(game);
                        });

                        deleteBtn.setOnAction((event) -> {
                            Game game = getTableView().getItems().get(getIndex());
                            onDeleteGame(game);
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(pane);
                        }
                    }
                };
                return cell;
            }
        };

        actionsColumn.setCellFactory(cellFactory);
    }

    private void onEditGame(Game game) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    com.gamemanager.gamecollectionmanager.HelloApplication.class.getResource("GameAddDialog.fxml"));
            javafx.scene.Parent page = loader.load();

            javafx.stage.Stage dialogStage = new javafx.stage.Stage();
            dialogStage.setTitle("Edit Game");
            dialogStage.initModality(javafx.stage.Modality.WINDOW_MODAL);
            dialogStage.initOwner(gameTable.getScene().getWindow());
            javafx.scene.Scene scene = new javafx.scene.Scene(page);
            scene.getStylesheets().add(com.gamemanager.gamecollectionmanager.HelloApplication.class
                    .getResource("styles.css").toExternalForm());
            dialogStage.setScene(scene);

            GameAddDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setGame(game); // Pre-fill data

            dialogStage.showAndWait();

            // Just refresh list, object is updated by reference or we save explicitly
            // In my dialog implementation, I updated the resultGame object properties.
            // Now I need to persist it.
            // Wait, my dialog modifies 'resultGame'. If I passed the existing game, it
            // modified it.
            // So I just need to call update in DB.

            Game result = controller.getResultGame();
            if (result != null) {
                gameService.updateGame(result);
                loadGames();
            }

        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    private void onDeleteGame(Game game) {
        // In real app, show confirmation alert
        gameService.deleteGame(game);
        loadGames();
    }

    private void loadGames() {
        List<Game> games;
        if ("ALL".equals(filterMode)) {
            games = gameService.getGamesForCurrentUser();
        } else {
            games = gameService.getGamesByStatus(filterMode);
        }
        gameList = FXCollections.observableArrayList(games);
        gameTable.setItems(gameList);
    }

    @FXML
    private void onAddGameClick() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    com.gamemanager.gamecollectionmanager.HelloApplication.class.getResource("GameAddDialog.fxml"));
            javafx.scene.Parent page = loader.load();

            javafx.stage.Stage dialogStage = new javafx.stage.Stage();
            dialogStage.setTitle("Add Game");
            dialogStage.initModality(javafx.stage.Modality.WINDOW_MODAL);
            dialogStage.initOwner(gameTable.getScene().getWindow());
            javafx.scene.Scene scene = new javafx.scene.Scene(page);
            scene.getStylesheets().add(com.gamemanager.gamecollectionmanager.HelloApplication.class
                    .getResource("styles.css").toExternalForm());
            dialogStage.setScene(scene);

            GameAddDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);

            dialogStage.showAndWait();

            Game newGame = controller.getResultGame();
            if (newGame != null) {
                gameService.addGame(newGame);
                loadGames();
            }

        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onRefreshClick() {
        loadGames();
    }
}
