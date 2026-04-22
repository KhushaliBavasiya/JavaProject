# Memory Matching Game

A JavaFX memory matching game built with the FXML + Controller pattern.

## Features

- 4x4 card grid
- Random shuffle at game start
- Click two cards at a time
- Matched pairs remain visible
- Unmatched cards flip back after a short delay
- Move counter and pair counter
- Restart button
- Game over message when all pairs are found
- Simple emoji-based cards and basic flip-style animation

## Project Structure

```text
MemoryMatchingGame/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/memorygame/
│       │       ├── Main.java
│       │       ├── controller/GameController.java
│       │       ├── model/Card.java
│       │       └── util/GameUtils.java
│       └── resources/
│           └── com/example/memorygame/
│               ├── view/game.fxml
│               └── styles/style.css
├── pom.xml
└── README.md
```

## Run

### With Maven

```bash
mvn clean javafx:run
```

### Build an executable JAR target

```bash
mvn clean package
```

## Notes

- The default board size is 4x4.
- To change the size, update `GRID_SIZE` and `PAIRS` in `GameController.java` and adjust the FXML grid constraints if you move to 6x6.
