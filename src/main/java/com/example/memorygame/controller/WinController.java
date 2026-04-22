package com.example.memorygame.controller;

import com.example.memorygame.Main;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class WinController {

    @FXML
    private Label resultLabel;

    public void setResultText(int moves, String timeText) {
        resultLabel.setText("Total Moves: " + moves + "    Time: " + timeText);
    }

    @FXML
    private void handlePlayAgain() {
        Main.showGame();
    }

    @FXML
    private void handleBackToHome() {
        Main.showHome();
    }
}
