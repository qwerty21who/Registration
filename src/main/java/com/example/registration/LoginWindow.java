package com.example.registration;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginWindow {
    public void show(Stage stage) {
        stage.setTitle("Login");

        Label title = new Label("Sign In");
        title.getStyleClass().add("title-label");

        Label subtitle = new Label("Enter your details to continue");
        subtitle.getStyleClass().add("subtitle-label");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("glass-field");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("glass-field");

        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("error-label");

        Button loginBtn = new Button("Sign In");
        loginBtn.getStyleClass().add("btn-primary");

        Button registerBtn = new Button("Create an account");
        registerBtn.getStyleClass().add("btn-secondary");

        loginBtn.setOnAction(e -> {
            if (FileManager.checkCredentials(usernameField.getText(), passwordField.getText())) {
                new WelcomeScreen().show(stage, usernameField.getText());
            } else {
                messageLabel.setText("Incorrect username or password.");
            }
        });

        registerBtn.setOnAction(e -> new RegistrationWindow().show(stage));

        VBox card = new VBox(10, title, subtitle, usernameField, passwordField,
                loginBtn, registerBtn, messageLabel);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("glass-card");
        card.setMaxWidth(388);

        StackPane root = new StackPane(card);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 480, 540);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }
}