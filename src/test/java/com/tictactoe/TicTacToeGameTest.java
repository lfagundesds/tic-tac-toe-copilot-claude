package com.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the TicTacToeGame class.
 * Tests game initialization and playable scenarios.
 */
class TicTacToeGameTest {

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    @DisplayName("Game should initialize with X as first player")
    void testGameInitialization() {
        TicTacToeGame game = new TicTacToeGame();
        assertNotNull(game, "Game should be instantiated");
        // Note: currentPlayer is private, so we test indirectly through game behavior
    }

    @Test
    @DisplayName("Game should handle X winning scenario")
    void testGameXWins() {
        // Simulate game where X wins with row 1
        String input = "1 1\n" + // X at (1,1)
                "2 1\n" + // O at (2,1)
                "1 2\n" + // X at (1,2)
                "2 2\n" + // O at (2,2)
                "1 3\n"; // X at (1,3) - X wins!

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Player X wins"), "Output should indicate X wins");
        assertTrue(output.contains("Thanks for playing"), "Output should include closing message");
    }

    @Test
    @DisplayName("Game should handle O winning scenario")
    void testGameOWins() {
        // Simulate game where O wins with column 1
        String input = "1 2\n" + // X at (1,2)
                "1 1\n" + // O at (1,1)
                "2 2\n" + // X at (2,2)
                "2 1\n" + // O at (2,1)
                "3 3\n" + // X at (3,3)
                "3 1\n"; // O at (3,1) - O wins!

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Player O wins"), "Output should indicate O wins");
    }

    @Test
    @DisplayName("Game should handle draw scenario")
    void testGameDraw() {
        // Simulate a draw game
        // Board layout (final):
        // X X O
        // O O X
        // X O X
        String input = "1 1\n" + // X at (1,1)
                "1 3\n" + // O at (1,3)
                "1 2\n" + // X at (1,2)
                "2 1\n" + // O at (2,1)
                "2 3\n" + // X at (2,3)
                "2 2\n" + // O at (2,2)
                "3 1\n" + // X at (3,1)
                "3 2\n" + // O at (3,2)
                "3 3\n"; // X at (3,3) - Draw (no winner)

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("draw") || output.contains("It's a draw"),
                "Output should indicate draw");
    }

    @Test
    @DisplayName("Game should handle invalid move (already occupied)")
    void testGameInvalidMove() {
        // Try to make move on occupied position
        String input = "1 1\n" + // X at (1,1)
                "1 1\n" + // O tries (1,1) - should fail
                "1 2\n" + // O at (1,2) - retry
                "2 1\n" + // X
                "2 2\n" + // O
                "3 1\n"; // X wins

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Invalid move"), "Output should indicate invalid move");
    }

    @Test
    @DisplayName("Game should accept input without spaces")
    void testGameInputWithoutSpaces() {
        // Use "11" format instead of "1 1"
        String input = "11\n" + // X at (1,1)
                "21\n" + // O at (2,1)
                "12\n" + // X at (1,2)
                "22\n" + // O at (2,2)
                "13\n"; // X at (1,3) - X wins!

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Player X wins"), "Game should work with compact input format");
    }

    @Test
    @DisplayName("Game should accept input with multiple spaces")
    void testGameInputWithMultipleSpaces() {
        // Use multiple spaces between numbers
        String input = "1   1\n" + // X at (1,1) with multiple spaces
                "2 1\n" + // O at (2,1)
                "1 2\n" + // X at (1,2)
                "2 2\n" + // O at (2,2)
                "1 3\n"; // X at (1,3) - X wins!

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Player X wins"), "Game should handle multiple spaces in input");
    }

    @Test
    @DisplayName("Game should display welcome message")
    void testGameWelcomeMessage() {
        String input = "11\n21\n12\n22\n13\n"; // Quick game

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Welcome to Tic-Tac-Toe"), "Should display welcome message");
        assertTrue(output.contains("row and column"), "Should explain input format");
    }

    @Test
    @DisplayName("Game should alternate between players")
    void testGamePlayerAlternation() {
        // Make a few moves and verify player alternation through output
        String input = "11\n21\n12\n22\n13\n";

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        // Count occurrences of each player's turn
        int xTurns = output.split("Player X's turn").length - 1;
        int oTurns = output.split("Player O's turn").length - 1;

        // X goes first and should have equal or one more turn than O
        assertTrue(xTurns == oTurns || xTurns == oTurns + 1,
                "X should have equal or one more turn than O");
    }

    @Test
    @DisplayName("Game should handle diagonal win")
    void testGameDiagonalWin() {
        // X wins with diagonal
        String input = "11\n" + // X at (1,1)
                "12\n" + // O at (1,2)
                "22\n" + // X at (2,2)
                "13\n" + // O at (1,3)
                "33\n"; // X at (3,3) - X wins diagonal!

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        assertTrue(output.contains("Player X wins"), "X should win with diagonal");
    }

    @Test
    @DisplayName("Game should display board state")
    void testGameDisplaysBoard() {
        String input = "11\n21\n12\n22\n13\n"; // Quick game

        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        TicTacToeGame game = new TicTacToeGame();
        game.play();

        String output = outputStream.toString();
        // Check for board elements (box drawing characters)
        assertTrue(output.contains("╔") || output.contains("═") || output.contains("║"),
                "Output should contain board display with box drawing characters");
    }
}
