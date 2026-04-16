package de.tictactoe;

public class Game {
    private final Board board;
    private Player currentPlayer;
    private GameState state;

    public Game(int boardSize) {
        this.board = new Board(boardSize);
        this.currentPlayer = Player.X;
        this.state = GameState.RUNNING;
    }

    public boolean makeMove(int row, int col) {
        if (state != GameState.RUNNING) {
            return false;
        }
        char mark = (currentPlayer == Player.X) ? 'X' : 'O';
        board.placeMark(row, col, mark);
        if (board.isWin(mark)) {
            state = (currentPlayer == Player.X) ? GameState.WIN_X : GameState.WIN_O;
            return true;
        }
        if (board.isFull()) {
            state = GameState.DRAW;
            return true;
        }
        // Switch player
        currentPlayer = (currentPlayer == Player.X) ? Player.O : Player.X;
        return true;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameState getState() {
        return state;
    }

    public void reset() {
        // Reset the underlying board by recreating it
        // Reinitialize board with the same size
        // (Assuming Board size is fixed and accessible)
        // Instead, recreate a fresh board instance if needed

    }
}