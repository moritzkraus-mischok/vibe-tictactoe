package de.tictactoe;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import static com.almasb.fxgl.dsl.FXGL.*;

public class MainFXGL extends GameApplication {
    private final int size = 3;

    private final Button[][] buttons = new Button[size][size];

    private final Game game = new Game(size);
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

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Button b = new Button(" ");
                b.setPrefSize(180, 180);

                final int rr = r;
                final int cc = c;

                b.setOnAction(e -> {
                    if (game.makeMove(rr, cc)) {
                        b.setText(String.valueOf(game.getBoard().getMark(rr, cc)));
                        updateStatusLabel();
                        checkGameState();
                    }
                });

                grid.add(b, c, r);
                buttons[r][c] = b;
            }
        }

        statusLabel = new Label();
        statusLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

        Button restartButton = new Button("Restart");
        restartButton.setOnAction(e -> restartGame());

        GridPane uiRoot = new GridPane();
        uiRoot.setPadding(new Insets(10));
        uiRoot.setHgap(5);
        uiRoot.setVgap(10);

        uiRoot.add(statusLabel, 0, 1);
        uiRoot.add(restartButton, 0, 2);
        uiRoot.add(grid, 0, 3);

        getGameScene().addUINode(uiRoot);

        updateStatusLabel();
    }

    private void restartGame() {
        game.reset();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                buttons[r][c].setText(" ");
                buttons[r][c].setDisable(false);
            }
        }

        updateStatusLabel();
    }

    private void updateStatusLabel() {
        if (game.getState() == GameState.RUNNING) {
            statusLabel.setText("Turn: " + game.getCurrentPlayer());
            statusLabel.setTextFill(Color.WHITE);
        }
    }

    private void checkGameState() {
        GameState currentState = game.getState();

        if (currentState == GameState.WIN_X) {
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
