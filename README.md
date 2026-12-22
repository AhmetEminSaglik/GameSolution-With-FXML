# Game Solution (JavaFX)

🔗 **[Web demo](https://aesaglik.com/projects/launch/PathExplorerGame)**: a playable React version of the game. The solving algorithm, which is the main goal of this project, is written in Java and lives in this repo.

▶️ **[Video](https://www.youtube.com/watch?v=CuqyXDdQcRA&list=PLkpzlWtSe0YKqFZrSnbHW42617OvtF43p)** · 💼 **[LinkedIn post](https://www.linkedin.com/posts/ahmeteminsaglik_java-javafx-algorithm-activity-7086650246633521154-jvPQ?utm_source=share&utm_medium=member_desktop)** · 🖥️ **[Console version](https://github.com/AhmetEminSaglik/GameSolution-Algorithm-Console)**

A puzzle game and a robot that solves it. My best score by hand was 97 out of 100, so I wrote an algorithm that finds the solutions.

<img src="ImagesFromGame/4-10_10-Gameover.png" alt="A finished game on a 10x10 board">

## The game

Start on any square of the board and visit every square once. You move by jumping over 2 squares in a straight line or 1 square diagonally. The game ends when there is no legal move left.

## The solution

The first algorithm tries every legal move. The second one gives each move a weight and leaves dead ends early. On a 6x6 board both find the same 8.25 million solutions, and the second one is about 25 times faster in my measurements.

The algorithms are in `src/algorithm/game/gamerepo/player/robot/solution`.

## Technologies

Java, JavaFX, FXML

## Run

**With the jar:** download [GameWithFXML.jar](https://github.com/AhmetEminSaglik/GameSolution-With-FXML/blob/deploy/JavaFx-jar/GameWithFXML.jar). It needs Java 17 and works on Windows.

```
java -jar GameWithFXML.jar
```

**In IntelliJ IDEA:** you need JDK 16 or newer and the [JavaFX SDK](https://gluonhq.com/products/javafx/).

1. Clone and open the project:

   ```
   git clone https://github.com/AhmetEminSaglik/GameSolution-With-FXML.git
   ```

2. Go to Run > Edit Configurations > VM options and add this line with your own JavaFX path:

   ```
   --module-path "your_javafx_sdk\lib" --add-modules javafx.controls,javafx.fxml
   ```

3. Run `main.Main`.

## Screenshots

<table>
<tr><td width="50%"><img src="ImagesFromGame/6-mainMenu.png" alt="Main menu"><br>Main menu</td><td width="50%"><img src="ImagesFromGame/7-PlayerSelectMenu.png" alt="Choose a person or the robot"><br>Choose a person or the robot</td></tr>
<tr><td width="50%"><img src="ImagesFromGame/8-GameSquareSelectScene.png" alt="Choose the board size"><br>Choose the board size</td><td width="50%"><img src="ImagesFromGame/9-WholeGamePlayScene.png" alt="Game screen"><br>Game screen</td></tr>
<tr><td width="50%"><img src="ImagesFromGame/2-10_10-FirstStep.png" alt="First step"><br>First step</td><td width="50%"><img src="ImagesFromGame/3-10_10-TikSteps.png" alt="Visited squares"><br>Visited squares</td></tr>
</table>
