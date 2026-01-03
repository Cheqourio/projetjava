package com.gamemanager.gamecollectionmanager.services;

import com.gamemanager.gamecollectionmanager.models.Game;
import com.gamemanager.gamecollectionmanager.models.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class GameService {

    private final MongoCollection<Game> gameCollection;

    public GameService() {
        this.gameCollection = DatabaseService.getInstance().getDatabase().getCollection("games", Game.class);
    }

    public void addGame(Game game) {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser != null) {
            game.setUserId(currentUser.getId());
            game.setId(new ObjectId());
            gameCollection.insertOne(game);
        }
    }

    public List<Game> getGamesForCurrentUser() {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return new ArrayList<>();

        List<Game> games = new ArrayList<>();
        gameCollection.find(Filters.eq("userId", currentUser.getId())).into(games);
        return games;
    }

    public List<Game> getGamesByStatus(String status) {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return new ArrayList<>();

        List<Game> games = new ArrayList<>();
        gameCollection.find(Filters.and(
                Filters.eq("userId", currentUser.getId()),
                Filters.eq("status", status))).into(games);
        return games;
    }

    public void updateGame(Game game) {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser != null) {
            // Ensure we are updating a game that belongs to the current user
            gameCollection.replaceOne(Filters.and(
                    Filters.eq("_id", game.getId()),
                    Filters.eq("userId", currentUser.getId())), game);
        }
    }

    public void deleteGame(Game game) {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser != null) {
            gameCollection.deleteOne(Filters.and(
                    Filters.eq("_id", game.getId()),
                    Filters.eq("userId", currentUser.getId())));
        }
    }

    public long getTotalGameCount() {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return 0;
        return gameCollection.countDocuments(Filters.eq("userId", currentUser.getId()));
    }

    public long getGameCountByStatus(String status) {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return 0;
        return gameCollection.countDocuments(Filters.and(
                Filters.eq("userId", currentUser.getId()),
                Filters.eq("status", status)));
    }

    public double getAverageRating() {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return 0;

        List<Game> games = getGamesForCurrentUser();
        if (games.isEmpty())
            return 0;

        return games.stream().mapToInt(Game::getRating).average().orElse(0.0);
    }

    public java.util.Map<String, Long> getGenreDistribution() {
        User currentUser = AuthenticationService.getCurrentUser();
        if (currentUser == null)
            return new java.util.HashMap<>();

        List<Game> games = getGamesForCurrentUser();
        return games.stream()
                .collect(
                        java.util.stream.Collectors.groupingBy(Game::getGenre, java.util.stream.Collectors.counting()));
    }
}
