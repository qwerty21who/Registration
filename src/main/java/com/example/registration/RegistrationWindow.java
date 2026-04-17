package com.example.registration;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class RegistrationWindow {
    public void show(Stage stage) {
        stage.setTitle("Create Account");

        Label title = new Label("Create Account");
        title.getStyleClass().add("title-label");

        Label subtitle = new Label("Fill in your information below");
        subtitle.getStyleClass().add("subtitle-label");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("glass-field");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.getStyleClass().add("glass-field");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("glass-field");

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm Password");
        confirmField.getStyleClass().add("glass-field");

        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("error-label");

        Button registerBtn = new Button("Register");
        registerBtn.getStyleClass().add("btn-primary");

        Button backBtn = new Button("Back to Sign In");
        backBtn.getStyleClass().add("btn-secondary");

        registerBtn.setOnAction(e -> {
            String u = usernameField.getText(), em = emailField.getText();
            String p = passwordField.getText(), c = confirmField.getText();

            messageLabel.getStyleClass().setAll("error-label");

            if (u.isEmpty() || em.isEmpty() || p.isEmpty() || c.isEmpty()) {
                messageLabel.setText("All fields are required.");
                return;
            }
            if (!p.equals(c)) {
                messageLabel.setText("Passwords do not match.");
                return;
            }
            if (FileManager.userExists(u)) {
                messageLabel.setText("Username already taken.");
                return;
            }

            FileManager.saveUser(u, p, em);
            messageLabel.getStyleClass().setAll("success-label");
            messageLabel.setText("Account created!");
            new LoginWindow().show(stage);
        });

        backBtn.setOnAction(e -> new LoginWindow().show(stage));

        VBox card = new VBox(10, title, subtitle, usernameField, emailField,
                passwordField, confirmField, registerBtn, backBtn, messageLabel);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("glass-card");
        card.setMaxWidth(388);

        StackPane root = new StackPane(card);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 480, 620);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }
}