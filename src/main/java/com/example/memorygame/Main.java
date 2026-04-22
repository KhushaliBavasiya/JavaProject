package com.example.memorygame;

import java.io.IOException;

import com.example.memorygame.controller.WinController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static final String STYLESHEET = "/com/example/memorygame/styles/style.css";
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        stage.setTitle("Memory Matching Game");
        stage.setMinWidth(760);
        stage.setMinHeight(620);
        showHome();
        stage.show();
    }

    public static void showHome() {
        loadScene("/com/example/memorygame/view/home.fxml", 980, 760);
    }

    public static void showGame() {
        loadScene("/com/example/memorygame/view/game.fxml", 980, 760);
    }

    public static void showWin(int moves, String timeText) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/com/example/memorygame/view/win.fxml"));
            Parent root = loader.load();
            WinController controller = loader.getController();
            controller.setResultText(moves, timeText);

            Scene scene = new Scene(root, 900, 700);
            scene.getStylesheets().add(Main.class.getResource(STYLESHEET).toExternalForm());
            primaryStage.setScene(scene);
            primaryStage.sizeToScene();
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load win screen", exception);
        }
    }

    public static void exitApp() {
        if (primaryStage != null) {
            primaryStage.close();
        }
    }

    private static void loadScene(String resourcePath, double width, double height) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(resourcePath));
            Parent root = loader.load();
            Scene scene = new Scene(root, width, height);
            scene.getStylesheets().add(Main.class.getResource(STYLESHEET).toExternalForm());
            primaryStage.setScene(scene);
            primaryStage.sizeToScene();
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load scene: " + resourcePath, exception);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
