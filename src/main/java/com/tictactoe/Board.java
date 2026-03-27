package com.tictactoe;

/**
 * Represents the Tic-Tac-Toe game board.
 */
public class Board {
    private char[][] grid;
    private static final int SIZE = 3;

    public Board() {
        grid = new char[SIZE][SIZE];
        initializeBoard();
    }

    /**
     * Initialize the board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    /**
     * Display the current state of the board.
     */
    public void display() {
        System.out.println("\n    1   2   3");
        System.out.println("  ╔═══╦═══╦═══╗");
        for (int i = 0; i < SIZE; i++) {
            System.out.print((i + 1) + " ║");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(" " + grid[i][j] + " ");
                System.out.print("║");
            }
            System.out.println();

            if (i < SIZE - 1) {
                System.out.println("  ╠═══╬═══╬═══╣");
            }
        }
        System.out.println("  ╚═══╩═══╩═══╝");
    }

    /**
     * Make a move on the board.
     * 
     * @param row    Row position (1-3)
     * @param col    Column position (1-3)
     * @param player Player symbol (X or O)
     * @return true if move was successful, false if position is taken
     */
    public boolean makeMove(int row, int col, char player) {
        if (row < 1 || row > 3 || col < 1 || col > 3) {
            return false;
        }

        // Convert to 0-indexed
        int r = row - 1;
        int c = col - 1;

        if (grid[r][c] == ' ') {
            grid[r][c] = player;
            return true;
        }

        return false;
    }

    /**
     * Check if a player has won.
     * 
     * @param player Player symbol to check
     * @return true if player has won
     */
    public boolean checkWinner(char player) {
        // Check rows
        for (int i = 0; i < SIZE; i++) {
            if (grid[i][0] == player && grid[i][1] == player && grid[i][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < SIZE; j++) {
            if (grid[0][j] == player && grid[1][j] == player && grid[2][j] == player) {
                return true;
            }
        }

        // Check diagonals
        if (grid[0][0] == player && grid[1][1] == player && grid[2][2] == player) {
            return true;
        }
        if (grid[0][2] == player && grid[1][1] == player && grid[2][0] == player) {
            return true;
        }

        return false;
    }

    /**
     * Check if the board is full (draw condition).
     * 
     * @return true if no empty spaces remain
     */
    public boolean isFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (grid[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
