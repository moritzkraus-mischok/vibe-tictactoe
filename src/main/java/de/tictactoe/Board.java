package de.tictactoe;

public class Board {
    private final char[][] grid;
    private final int size;

    public Board(int size) {
        this.size = size;
        this.grid = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public void placeMark(int row, int col, char player) {
        if (row >= 0 && row < size && col >= 0 && col < size && grid[row][col] == ' ') {
            grid[row][col] = player;
        }
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isWin(char player) {
        // Check rows
        for (int i = 0; i < size; i++) {
            if (grid[i][0] == player && checkRange(i, 0, 0, 1)) {
                return true;
            }
        }
        // Check columns
        for (int j = 0; j < size; j++) {
            if (grid[0][j] == player && checkRange(0, j, 1, 0)) {
                return true;
            }
        }
        // Check diagonals
        if (grid[0][0] == player && checkRange(0, 0, 1, 1)) {
            return true;
        }
        if (grid[0][size-1] == player && checkRange(0, size-1, 1, -1)) {
            return true;
        }
        return false;
    }

    private boolean checkRange(int row, int col, int dr, int dc) {
        char player = grid[row][col];
        if (player == ' ') return false;

        for (int i = 1; i < size; i++) {
            if (grid[row + i*dr][col + i*dc] != player) {
                return false;
            }
        }
        return true;
    }

    public char getMark(int row, int col) {
        return grid[row][col];
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j]);
                if (j < size - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < size - 1) {
                System.out.println("-----");
            }
        }
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public int getSize() {
        return size;
    }
}
