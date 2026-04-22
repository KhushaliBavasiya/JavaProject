package com.example.memorygame.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class HomeController {

    @FXML
    private void handleStartGame() {
        com.example.memorygame.Main.showGame();
    }

    @FXML
    private void handleInstructions() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("How to Play");
        alert.setHeaderText("Memory Matching Game");

        Label titleLabel = new Label("Game Instructions");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: 700;");

        TextArea instructionsArea = new TextArea(
                "1. Choose a difficulty level from the dropdown.\n"
              + "2. Click Start Game to begin.\n"
              + "3. Flip two cards at a time.\n"
              + "4. If the two cards match, they stay visible and count as a pair.\n"
              + "5. If the two cards do not match, they flip back after a short delay.\n"
              + "6. Only two cards can be open at once.\n"
              + "7. Use the Restart Game button to start over at any time.\n"
              + "8. Timer, moves, and matched pairs are tracked on screen.\n"
              + "9. Match all pairs to win the game.");
        instructionsArea.setWrapText(true);
        instructionsArea.setEditable(false);
        instructionsArea.setFocusTraversable(false);
        instructionsArea.setPrefRowCount(10);
        instructionsArea.setPrefColumnCount(38);
        instructionsArea.setStyle("-fx-font-size: 13px;");

        VBox content = new VBox(12, titleLabel, instructionsArea);
        content.setPadding(new Insets(10, 0, 0, 0));

        alert.getDialogPane().setContent(content);
        alert.getDialogPane().setPrefWidth(560);
        alert.showAndWait();
    }

    @FXML
    private void handleExit() {
        com.example.memorygame.Main.exitApp();
    }
}
