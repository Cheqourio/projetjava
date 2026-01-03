package com.gamemanager.gamecollectionmanager.services;

import com.gamemanager.gamecollectionmanager.models.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.types.ObjectId;
import org.mindrot.jbcrypt.BCrypt;

public class AuthenticationService {

    private final MongoCollection<User> userCollection;
    private static User currentUser;

    public AuthenticationService() {
        this.userCollection = DatabaseService.getInstance().getDatabase().getCollection("users", User.class);
    }

    public User register(String username, String password, String email) throws Exception {
        if (userCollection.find(Filters.eq("username", username)).first() != null) {
            throw new Exception("Username already exists");
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        User newUser = new User(username, hashedPassword, email);
        newUser.setId(new ObjectId());

        userCollection.insertOne(newUser);
        return newUser;
    }

    public User login(String username, String password) throws Exception {
        User user = userCollection.find(Filters.eq("username", username)).first();

        if (user == null) {
            throw new Exception("User not found");
        }

        if (BCrypt.checkpw(password, user.getPassword())) {
            currentUser = user;
            return user;
        } else {
            throw new Exception("Invalid password");
        }
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }
}
