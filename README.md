# Tic-Tac-Toe (Java) with FXGL UI

This project implements a simple Tic-Tac-Toe game using Java and FXGL for a lightweight UI.

What’s included
- Core game model: Board, Game, Player, GameState
- FXGL-based UI skeleton: 3x3 grid wired to the game logic
- Maven setup with FXGL dependency

How to run
- Prerequisites: Java 11+, Maven
- Build: mvn -DskipTests package
- Run:
  - Option A (manual classpath):
    - mvn dependency:build-classpath -Dmdep.outputFile=cp.txt
    - java -cp "$(cat cp.txt):target/tictactoe-1.0-SNAPSHOT.jar" de.tictactoe.MainFXGL
  - Option B (exec plugin):
    - mvn exec:java -Dexec.mainClass="de.tictactoe.MainFXGL" (if you add the plugin)

Notes
- The code currently wires a basic FXGL 3x3 grid to the core game logic.
- Reset flow and status displays are planned enhancements.
