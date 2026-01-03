package com.gamemanager.gamecollectionmanager.models;

import org.bson.types.ObjectId;
import java.util.Date;

public class Game {
    private ObjectId id;
    private ObjectId userId; // Link to the user who owns this game
    private String title;
    private String platform;
    private String genre;
    private String status; // "PLAYING", "COMPLETED", "BACKLOG", "WISHLIST"
    private int rating; // 0-10
    private double completionTime; // hours
    private Date releaseDate;
    private Date addedDate;

    public Game() {
        this.addedDate = new Date();
    }

    public Game(ObjectId userId, String title, String platform, String genre, String status) {
        this.userId = userId;
        this.title = title;
        this.platform = platform;
        this.genre = genre;
        this.status = status;
        this.addedDate = new Date();
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getUserId() {
        return userId;
    }

    public void setUserId(ObjectId userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public double getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(double completionTime) {
        this.completionTime = completionTime;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }
}
