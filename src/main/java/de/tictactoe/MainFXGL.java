package de.tictactoe;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import static com.almasb.fxgl.dsl.FXGL.*;

public class MainFXGL extends GameApplication {
    private static final int SIZE = 3;
    private static final double CELL_SIZE = 160;

    private final Button[][] buttons = new Button[SIZE][SIZE];

    private final Game game = new Game(SIZE);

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
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(5);
        grid.setVgap(5);

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Button b = new Button(" ");
                b.setPrefSize(CELL_SIZE, CELL_SIZE);

                final int rr = r;
                final int cc = c;

                b.setOnAction(e -> {
                    if (game.makeMove(rr, cc)) {
                        b.setText(String.valueOf(game.getBoard().getMark(rr, cc)));
                        updateTurnIndicator();
                        updateEndStateIfNeeded();
                    }
                });

                grid.add(b, c, r);
                buttons[r][c] = b;
            }
        }

        statusLabel = new Label();
        statusLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: black;");

        Button restartButton = new Button("Restart");
        restartButton.setOnAction(e -> restartGame());

        HBox topBar = new HBox(12, statusLabel, restartButton);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(0, 10, 0, 10));

        VBox root = new VBox(10, topBar, grid);
        root.setPadding(new Insets(10));

        getGameScene().addUINode(root);

        updateTurnIndicator();
    }

    private void restartGame() {
        game.reset();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                buttons[r][c].setText(" ");
                buttons[r][c].setDisable(false);
            }
        }

        updateTurnIndicator();
    }

    /** Turn indicator (current player to move). */
    private void updateTurnIndicator() {
        if (game.getState() == GameState.RUNNING) {
            statusLabel.setText("Turn: " + game.getCurrentPlayer());
        }
    }

    private void updateEndStateIfNeeded() {
        GameState currentState = game.getState();

        if (currentState == GameState.WIN_X) {
            statusLabel.setText("Player X Wins!");
            statusLabel.setTextFill(Color.LIMEGREEN);
            disableBoard();
        } else if (currentState == GameState.WIN_O) {
            statusLabel.setText("Player O Wins!");
            statusLabel.setTextFill(Color.LIMEGREEN);
            disableBoard();
        } else if (currentState == GameState.DRAW) {
            statusLabel.setText("It's a Draw!");
            statusLabel.setTextFill(Color.ORANGE);
            disableBoard();
        }
    }

    private void disableBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                buttons[r][c].setDisable(true);
            }
        }
    }

    public static void main(String[] args) {
        com.almasb.fxgl.app.GameApplication.launch(MainFXGL.class, args);
    }
}
