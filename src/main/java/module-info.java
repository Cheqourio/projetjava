module com.gamemanager.gamecollectionmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive org.mongodb.driver.sync.client;
    requires transitive org.mongodb.bson;
    requires transitive org.mongodb.driver.core;
    requires jbcrypt;

    opens com.gamemanager.gamecollectionmanager to javafx.fxml;
    opens com.gamemanager.gamecollectionmanager.controllers to javafx.fxml;
    opens com.gamemanager.gamecollectionmanager.models to org.mongodb.bson;

    exports com.gamemanager.gamecollectionmanager;
    exports com.gamemanager.gamecollectionmanager.controllers;
    exports com.gamemanager.gamecollectionmanager.models;
}