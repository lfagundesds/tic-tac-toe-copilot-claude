package com.tictactoe;

import java.util.Scanner;

/**
 * Main class for the Tic-Tac-Toe game.
 */
public class TicTacToeGame {
    private Board board;
    private Scanner scanner;
    private char currentPlayer;

    public TicTacToeGame() {
        this.board = new Board();
        this.scanner = new Scanner(System.in);
        this.currentPlayer = 'X';
    }

    /**
     * Start and run the game loop.
     */
    public void play() {
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("Players take turns entering row and column (1-3)");
        System.out.println("Examples: '1 1' or '11' for row 1, column 1");
        System.out.println();

        boolean gameRunning = true;

        while (gameRunning) {
            board.display();
            System.out.println("\nPlayer " + currentPlayer + "'s turn");

            int[] move = getPlayerMove();
            if (board.makeMove(move[0], move[1], currentPlayer)) {
                if (board.checkWinner(currentPlayer)) {
                    board.display();
                    System.out.println("\n🎉 Player " + currentPlayer + " wins! 🎉");
                    gameRunning = false;
                } else if (board.isFull()) {
                    board.display();
                    System.out.println("\n🤝 It's a draw! 🤝");
                    gameRunning = false;
                } else {
                    // Switch player
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            } else {
                System.out.println("Invalid move! That position is already taken.");
            }
        }

        System.out.println("\nThanks for playing!");
        scanner.close();
    }

    /**
     * Get a valid move from the player.
     * 
     * @return array with [row, column] (1-indexed)
     */
    private int[] getPlayerMove() {
        int row = -1;
        int col = -1;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter row and column (e.g., '1 1' or '11'): ");
            try {
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Please enter row and column (1-3)");
                    continue;
                }

                // Check if input contains a space
                if (input.contains(" ")) {
                    String[] parts = input.split("\\s+");
                    if (parts.length == 2) {
                        row = Integer.parseInt(parts[0]);
                        col = Integer.parseInt(parts[1]);
                    } else {
                        System.out.println("Please enter exactly two numbers (row and column)");
                        continue;
                    }
                } else if (input.length() == 2) {
                    // No space: treat as two single digits
                    row = Character.getNumericValue(input.charAt(0));
                    col = Character.getNumericValue(input.charAt(1));
                } else {
                    System.out.println("Please enter row and column (e.g., '1 1' or '11')");
                    continue;
                }

                if (row >= 1 && row <= 3 && col >= 1 && col <= 3) {
                    validInput = true;
                } else {
                    System.out.println("Row and column must be between 1 and 3");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter row and column (e.g., '1 1' or '11')");
            }
        }

        return new int[] { row, col };
    }

    /**
     * Main entry point.
     */
    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame();
        game.play();
    }
}
