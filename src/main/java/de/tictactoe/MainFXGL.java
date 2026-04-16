package de.tictactoe;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import static com.almasb.fxgl.dsl.FXGL.*;

public class MainFXGL extends GameApplication {
    private final int size = 3;
    private Button[][] buttons = new Button[size][size];
    private Board board = new Board(size);
    private Game game = new Game(size);
    private Label statusLabel;

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setTitle("TicTacToe");
        settings.setVersion("0.1");
        settings.setWidth(600);
        settings.setHeight(600);
        settings.setProfilingEnabled(false);
    }

    @Override
    protected void initGame() {
        // Build simple FX grid UI for TicTacToe
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(5);
        grid.setVgap(5);
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Button b = new Button(" ");
                b.setPrefSize(180,180);
                final int rr = r, cc = c;
                b.setOnAction(e -> {
                    if (game.makeMove(rr, cc)) {
                        String playerMark = String.valueOf(game.getBoard().getMark(rr, cc));
                        b.setText(playerMark);
                        updateStatusLabel();
                        checkGameState();
                    }
                });
                grid.add(b, c, r);
                buttons[r][c] = b;
            }
        }

        // Status Label
        statusLabel = new Label("Turn: X");
        statusLabel.getStyleClass().add("game-label"); // Example class for styling
        statusLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white;"); // Basic styling

        GridPane uiRoot = new GridPane();
        uiRoot.setPadding(new Insets(10));
        uiRoot.setHgap(5);
        uiRoot.setVgap(5);
        uiRoot.add(grid, 0, 0); // Board grid
        uiRoot.add(statusLabel, 0, 1); // Status label below the board

        getGameScene().addUINode(uiRoot); // This line now uses the static import
    }

    private void updateStatusLabel() {
        if (game.getState() == GameState.RUNNING) {
            statusLabel.setText("Turn: " + (game.getCurrentPlayer() == Player.X ? "O" : "X")); // Show next player's turn
            statusLabel.setTextFill(Color.WHITE);
        } else {
            // Handle win/draw messages - this part will be expanded in later steps
        }
    }

    private void checkGameState() {
        GameState currentState = game.getState();
        if (currentState == GameState.RUNNING) {
            // Game is still running, continue
        } else if (currentState == GameState.WIN_X) {
            statusLabel.setText("Player X Wins!");
            statusLabel.setTextFill(Color.GREEN);
            disableBoard();
        } else if (currentState == GameState.WIN_O) {
            statusLabel.setText("Player O Wins!");
            statusLabel.setTextFill(Color.GREEN);
            disableBoard();
        } else if (currentState == GameState.DRAW) {
            statusLabel.setText("It's a Draw!");
            statusLabel.setTextFill(Color.ORANGE);
            disableBoard();
        }
    }

    private void disableBoard() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                buttons[r][c].setDisable(true);
            }
        }
    }

    public static void main(String[] args) {
        com.almasb.fxgl.app.GameApplication.launch(MainFXGL.class, args);
    }
}