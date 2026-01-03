package com.gamemanager.gamecollectionmanager.controllers;

import com.gamemanager.gamecollectionmanager.services.GameService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatisticsController {

    @FXML
    private Label totalGamesLabel;

    @FXML
    private Label completedGamesLabel;

    @FXML
    private Label backlogGamesLabel;

    @FXML
    private Label playingGamesLabel;

    @FXML
    private Label wishlistGamesLabel;

    @FXML
    private Label averageRatingLabel;

    @FXML
    private javafx.scene.chart.PieChart statusChart;

    @FXML
    private javafx.scene.chart.BarChart<String, Number> genreChart;

    private GameService gameService;

    public StatisticsController() {
        this.gameService = new GameService();
    }

    @FXML
    public void initialize() {
        loadStatistics();
    }

    private void loadStatistics() {
        long total = gameService.getTotalGameCount();
        long completed = gameService.getGameCountByStatus("COMPLETED");
        long backlog = gameService.getGameCountByStatus("BACKLOG");
        long playing = gameService.getGameCountByStatus("PLAYING");
        long wishlist = gameService.getGameCountByStatus("WISHLIST");

        animateLabel(totalGamesLabel, total);
        animateLabel(completedGamesLabel, completed);
        animateLabel(backlogGamesLabel, backlog);
        animateLabel(playingGamesLabel, playing);
        animateLabel(wishlistGamesLabel, wishlist);

        double avg = gameService.getAverageRating();
        averageRatingLabel.setText(String.format("%.1f", avg));

        // Populate PieChart
        if (statusChart != null) {
            statusChart.getData().clear();
            statusChart.getData().addAll(
                    new javafx.scene.chart.PieChart.Data("Completed", completed),
                    new javafx.scene.chart.PieChart.Data("Backlog", backlog),
                    new javafx.scene.chart.PieChart.Data("Playing", playing),
                    new javafx.scene.chart.PieChart.Data("Wishlist", wishlist));
        }

        // Populate BarChart
        if (genreChart != null) {
            genreChart.getData().clear();
            java.util.Map<String, Long> genreData = gameService.getGenreDistribution();
            javafx.scene.chart.XYChart.Series<String, Number> series = new javafx.scene.chart.XYChart.Series<>();
            series.setName("Games per Genre");

            for (java.util.Map.Entry<String, Long> entry : genreData.entrySet()) {
                if (entry.getKey() != null && !entry.getKey().isEmpty()) {
                    series.getData().add(new javafx.scene.chart.XYChart.Data<>(entry.getKey(), entry.getValue()));
                }
            }
            genreChart.getData().add(series);
        }
    }

    private void animateLabel(Label label, long endValue) {
        javafx.animation.Transition animation = new javafx.animation.Transition() {
            {
                setCycleDuration(javafx.util.Duration.millis(1000));
            }

            @Override
            protected void interpolate(double frac) {
                label.setText(String.valueOf(Math.round(endValue * frac)));
            }
        };
        animation.play();
    }
}
