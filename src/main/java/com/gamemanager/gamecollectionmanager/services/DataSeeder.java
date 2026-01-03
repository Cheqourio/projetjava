package com.gamemanager.gamecollectionmanager.services;

import com.gamemanager.gamecollectionmanager.models.Game;
import java.util.Arrays;
import java.util.List;

public class DataSeeder {

    public static void seedData() {
        GameService gameService = new GameService();
        if (gameService.getTotalGameCount() > 0) {
            return; // Don't seed if data exists
        }

        List<Game> sampleGames = Arrays.asList(
                // Playing
                new Game(null, "Elden Ring", "PC", "RPG", "PLAYING"),
                new Game(null, "Cyberpunk 2077", "PS5", "RPG", "PLAYING"),

                // Completed
                new Game(null, "The Witcher 3", "PC", "RPG", "COMPLETED"),
                new Game(null, "God of War", "PS4", "Action", "COMPLETED"),
                new Game(null, "Hollow Knight", "Switch", "Metroidvania", "COMPLETED"),

                // Backlog
                new Game(null, "Red Dead Redemption 2", "Xbox", "Adventure", "BACKLOG"),
                new Game(null, "Horizon Forbidden West", "PS5", "Action", "BACKLOG"),
                new Game(null, "Celeste", "PC", "Platformer", "BACKLOG"),

                // Wishlist
                new Game(null, "GTA VI", "PS5", "Action", "WISHLIST"),
                new Game(null, "Silksong", "PC", "Metroidvania", "WISHLIST"),
                new Game(null, "Hades II", "PC", "Roguelike", "WISHLIST"));

        for (Game game : sampleGames) {
            // Set some ratings for completed games
            if ("COMPLETED".equals(game.getStatus())) {
                game.setRating((int) (Math.random() * 3 + 7)); // Random rating 7-10
            }
            if ("PLAYING".equals(game.getStatus())) {
                game.setRating((int) (Math.random() * 5 + 5)); // Random rating 5-10
            }
            gameService.addGame(game);
        }
    }
}
