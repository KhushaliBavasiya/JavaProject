package com.example.memorygame.controller;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.memorygame.Main;
import com.example.memorygame.model.Card;
import com.example.memorygame.util.GameUtils;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

public class GameController {

    private enum Difficulty {
        EASY("Easy", 4, 4, 88, 10, Duration.seconds(1.25)),
        MEDIUM("Medium", 4, 5, 76, 9, Duration.seconds(1.0)),
        HARD("Hard", 6, 6, 56, 8, Duration.seconds(0.7));

        private final String label;
        private final int rows;
        private final int cols;
        private final int cardSize;
        private final int cardGap;
        private final Duration flipBackDelay;

        Difficulty(String label, int rows, int cols, int cardSize, int cardGap, Duration flipBackDelay) {
            this.label = label;
            this.rows = rows;
            this.cols = cols;
            this.cardSize = cardSize;
            this.cardGap = cardGap;
            this.flipBackDelay = flipBackDelay;
        }

        public String getLabel() {
            return label;
        }

        public int getRows() {
            return rows;
        }

        public int getCols() {
            return cols;
        }

        public int getCardSize() {
            return cardSize;
        }

        public int getCardGap() {
            return cardGap;
        }

        public Duration getFlipBackDelay() {
            return flipBackDelay;
        }

        public static Difficulty fromLabel(String label) {
            return Arrays.stream(values())
                    .filter(level -> level.label.equalsIgnoreCase(label))
                    .findFirst()
                    .orElse(EASY);
        }
    }

    @FXML
    private GridPane cardGrid;

    @FXML
    private Label moveLabel;

    @FXML
    private Label matchLabel;

    @FXML
    private Label timerLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private ComboBox<String> difficultyCombo;

    @FXML
    private Button restartButton;

    private final List<Card> cards = new ArrayList<>();
    private final List<Button> cardButtons = new ArrayList<>();

    private Card firstSelectedCard;
    private Card secondSelectedCard;
    private Button firstSelectedButton;
    private Button secondSelectedButton;
    private boolean boardLocked;
    private int moves;
    private int matchedPairs;
    private int secondsElapsed;
    private Timeline timerTimeline;
    private Difficulty currentDifficulty = Difficulty.EASY;

    @FXML
    private void initialize() {
        difficultyCombo.setItems(FXCollections.observableArrayList(
                Difficulty.EASY.getLabel(),
                Difficulty.MEDIUM.getLabel(),
                Difficulty.HARD.getLabel()));
        difficultyCombo.setValue(currentDifficulty.getLabel());

        timerTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            secondsElapsed++;
            updateTimerLabel();
        }));
        timerTimeline.setCycleCount(Timeline.INDEFINITE);

        restartGame();
    }

    @FXML
    private void handleDifficultyChange() {
        currentDifficulty = Difficulty.fromLabel(difficultyCombo.getValue());
        restartGame();
    }

    @FXML
    private void handleRestart() {
        restartGame();
    }

    private void restartGame() {
        cards.clear();
        cardButtons.clear();
        firstSelectedCard = null;
        secondSelectedCard = null;
        firstSelectedButton = null;
        secondSelectedButton = null;
        boardLocked = false;
        moves = 0;
        matchedPairs = 0;
        secondsElapsed = 0;
        currentDifficulty = Difficulty.fromLabel(difficultyCombo.getValue());

        moveLabel.setText("Moves: 0");
        matchLabel.setText("Pairs: 0 / " + getPairs());
        updateTimerLabel();
        statusLabel.setText("Find all matching pairs.");
        statusLabel.getStyleClass().remove("status-success");
        restartButton.setDisable(false);

        if (timerTimeline != null) {
            timerTimeline.stop();
            timerTimeline.playFromStart();
        }

        buildCards();
        renderCards();
    }

    private void buildCards() {
        List<String> values = GameUtils.generatePairs(getPairs());
        GameUtils.shuffle(values);

        for (int i = 0; i < values.size(); i++) {
            cards.add(new Card(i, values.get(i)));
        }
    }

    private void renderCards() {
        cardGrid.getChildren().clear();
        cardGrid.setHgap(currentDifficulty.getCardGap());
        cardGrid.setVgap(currentDifficulty.getCardGap());

        double gridWidth = (currentDifficulty.getCols() * currentDifficulty.getCardSize())
            + ((currentDifficulty.getCols() - 1) * currentDifficulty.getCardGap());
        double gridHeight = (currentDifficulty.getRows() * currentDifficulty.getCardSize())
            + ((currentDifficulty.getRows() - 1) * currentDifficulty.getCardGap());
        cardGrid.setMinSize(gridWidth, gridHeight);
        cardGrid.setPrefSize(gridWidth, gridHeight);
        cardGrid.setMaxSize(gridWidth, gridHeight);

        for (int index = 0; index < cards.size(); index++) {
            Card card = cards.get(index);
            Button button = createCardButton(card);
            cardButtons.add(button);

            int row = index / currentDifficulty.getCols();
            int col = index % currentDifficulty.getCols();
            cardGrid.add(button, col, row);
        }
    }

    private Button createCardButton(Card card) {
        Button button = new Button("?");
        double cardSize = currentDifficulty.getCardSize();
        double fontSize = Math.max(14, Math.min(26, cardSize * 0.28));
        button.setMinSize(cardSize, cardSize);
        button.setPrefSize(cardSize, cardSize);
        button.setMaxSize(cardSize, cardSize);
        button.setStyle("-fx-font-size: " + fontSize + "px; -fx-padding: 0;");
        button.setTextOverrun(OverrunStyle.CLIP);
        button.getStyleClass().add("card-button");
        button.setFocusTraversable(false);
        button.setOnAction(event -> handleCardClick(card, button));
        return button;
    }

    private void handleCardClick(Card card, Button button) {
        if (boardLocked || card.isMatched() || card.isFlipped()) {
            return;
        }

        revealCard(card, button);
        playSound(1);

        if (firstSelectedCard == null) {
            firstSelectedCard = card;
            firstSelectedButton = button;
            return;
        }

        secondSelectedCard = card;
        secondSelectedButton = button;
        moves++;
        moveLabel.setText("Moves: " + moves);
        boardLocked = true;
        compareSelectedCards();
    }

    private void compareSelectedCards() {
        if (firstSelectedCard == null || secondSelectedCard == null) {
            boardLocked = false;
            return;
        }

        if (firstSelectedCard.getValue().equals(secondSelectedCard.getValue())) {
            firstSelectedCard.setMatched(true);
            secondSelectedCard.setMatched(true);
            firstSelectedButton.getStyleClass().add("card-matched");
            secondSelectedButton.getStyleClass().add("card-matched");
            firstSelectedButton.setDisable(true);
            secondSelectedButton.setDisable(true);
            matchedPairs++;
            matchLabel.setText("Pairs: " + matchedPairs + " / " + getPairs());
            playSound(2);
            clearSelection();
            boardLocked = false;

            if (matchedPairs == getPairs()) {
                handleGameOver();
            }
            return;
        }

        PauseTransition pauseTransition = new PauseTransition(currentDifficulty.getFlipBackDelay());
        pauseTransition.setOnFinished(event -> {
            hideCard(firstSelectedCard, firstSelectedButton);
            hideCard(secondSelectedCard, secondSelectedButton);
            clearSelection();
            boardLocked = false;
            playSound(1);
        });
        pauseTransition.play();
    }

    private void handleGameOver() {
        if (timerTimeline != null) {
            timerTimeline.stop();
        }
        statusLabel.setText("Game Over! You matched all pairs in " + moves + " moves and " + formatTime() + ".");
        statusLabel.getStyleClass().add("status-success");
        restartButton.setDisable(false);
        cardButtons.forEach(button -> button.setDisable(true));
        playSound(3);
        Main.showWin(moves, formatTime());
    }

    private void revealCard(Card card, Button button) {
        card.setFlipped(true);
        button.setText(card.getValue());
        button.getStyleClass().removeAll("card-hidden", "card-matched");
        button.getStyleClass().add("card-revealed");
        playFlipAnimation(button);
    }

    private void hideCard(Card card, Button button) {
        card.setFlipped(false);
        button.setText("?");
        button.getStyleClass().remove("card-revealed");
        if (!card.isMatched()) {
            button.getStyleClass().add("card-hidden");
        }
        playFlipAnimation(button);
    }

    private void playFlipAnimation(Button button) {
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(90), button);
        scaleDown.setToX(0.88);
        scaleDown.setToY(0.88);

        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(120), button);
        scaleUp.setToX(1.0);
        scaleUp.setToY(1.0);

        FadeTransition fade = new FadeTransition(Duration.millis(180), button);
        fade.setFromValue(0.7);
        fade.setToValue(1.0);

        SequentialTransition transition = new SequentialTransition(scaleDown, scaleUp, fade);
        transition.play();
    }

    private void clearSelection() {
        firstSelectedCard = null;
        secondSelectedCard = null;
        firstSelectedButton = null;
        secondSelectedButton = null;
    }

    private int getPairs() {
        return (currentDifficulty.getRows() * currentDifficulty.getCols()) / 2;
    }

    private void updateTimerLabel() {
        timerLabel.setText("Time: " + formatTime());
    }

    private String formatTime() {
        int minutes = secondsElapsed / 60;
        int seconds = secondsElapsed % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    private void playSound(int count) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        for (int i = 0; i < count; i++) {
            toolkit.beep();
        }
    }
}
