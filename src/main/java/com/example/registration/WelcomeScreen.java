package com.example.registration;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class WelcomeScreen {
    public void show(Stage stage, String username) {
        stage.setTitle("Welcome");

        Label greeting = new Label("Good to see you,");
        greeting.getStyleClass().add("welcome-greeting");

        Label nameLabel = new Label(username);
        nameLabel.getStyleClass().add("welcome-name");

        Region divider = new Region();
        divider.getStyleClass().add("divider");

        Button logoutBtn = new Button("Sign Out");
        logoutBtn.getStyleClass().add("btn-secondary");
        logoutBtn.setOnAction(e -> new LoginWindow().show(stage));

        VBox card = new VBox(8, greeting, nameLabel, divider, logoutBtn);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("glass-card");
        card.setMaxWidth(388);

        StackPane root = new StackPane(card);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 480, 360);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }
}