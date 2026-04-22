# 🎮 Memory Matching Game (JavaFX)

A desktop-based Memory Matching Game built using **JavaFX** and the **FXML + Controller (MVC) pattern**.  
The goal of the game is to match all pairs of cards in the least number of moves.

---

## 🚀 Features

- 🧩 4x4 interactive card grid
- 🔀 Random card shuffle every game
- 👆 Click two cards at a time
- ✅ Matched cards stay visible
- ❌ Unmatched cards flip back automatically
- 📊 Move counter & pair tracker
- 🔄 Restart game functionality
- 🎉 Game completion screen
- 🎨 Styled UI using CSS
- 😀 Emoji-based card design

---

## 🛠️ Technologies Used

- Java
- JavaFX
- FXML (UI Design)
- Maven (Build Tool)

---

## 📁 Project Structure

JavaProject/
├── src/
│ └── main/
│ ├── java/
│ │ └── com/example/memorygame/
│ │ ├── Main.java
│ │ ├── controller/
│ │ ├── model/
│ │ └── util/
│ └── resources/
│ └── com/example/memorygame/
│ ├── view/
│ └── styles/
├── pom.xml
└── README.md

---

## ▶️ How to Run the Project

### 🔹 Using Maven

```bash
mvn clean javafx:run

mvn clean package
```
