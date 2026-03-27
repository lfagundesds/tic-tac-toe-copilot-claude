package com.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the Board class.
 * Tests all methods and branches.
 */
class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    // Test constructor and initialization
    @Test
    @DisplayName("Board should be initialized with empty spaces")
    void testBoardInitialization() {
        // Verify board is empty by checking that all positions can be occupied
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                assertTrue(board.makeMove(row, col, 'X'),
                        "Position (" + row + "," + col + ") should be empty after initialization");
            }
        }
    }

    // Test makeMove - valid moves
    @ParameterizedTest
    @CsvSource({
            "1, 1, X",
            "1, 2, O",
            "1, 3, X",
            "2, 1, O",
            "2, 2, X",
            "2, 3, O",
            "3, 1, X",
            "3, 2, O",
            "3, 3, X"
    })
    @DisplayName("makeMove should accept valid positions (1-3, 1-3)")
    void testMakeMoveValidPositions(int row, int col, char player) {
        assertTrue(board.makeMove(row, col, player),
                "Should accept valid move at (" + row + "," + col + ")");
    }

    // Test makeMove - invalid positions (out of bounds)
    @ParameterizedTest
    @CsvSource({
            "0, 1, X", // row too low
            "4, 1, X", // row too high
            "1, 0, X", // col too low
            "1, 4, X", // col too high
            "0, 0, X", // both too low
            "4, 4, X", // both too high
            "-1, 1, X", // negative row
            "1, -1, X" // negative col
    })
    @DisplayName("makeMove should reject out-of-bounds positions")
    void testMakeMoveInvalidPositions(int row, int col, char player) {
        assertFalse(board.makeMove(row, col, player),
                "Should reject out-of-bounds move at (" + row + "," + col + ")");
    }

    // Test makeMove - occupied positions
    @Test
    @DisplayName("makeMove should reject already occupied positions")
    void testMakeMoveOccupiedPosition() {
        // First move should succeed
        assertTrue(board.makeMove(1, 1, 'X'), "First move should succeed");

        // Second move to same position should fail
        assertFalse(board.makeMove(1, 1, 'O'), "Should reject move to occupied position");

        // Try various occupied positions
        board.makeMove(2, 2, 'O');
        assertFalse(board.makeMove(2, 2, 'X'), "Should reject move to occupied position");

        board.makeMove(3, 3, 'X');
        assertFalse(board.makeMove(3, 3, 'O'), "Should reject move to occupied position");
    }

    // Test checkWinner - row wins
    @Test
    @DisplayName("checkWinner should detect row 1 win")
    void testCheckWinnerRow1() {
        board.makeMove(1, 1, 'X');
        board.makeMove(1, 2, 'X');
        assertFalse(board.checkWinner('X'), "Should not win with incomplete row");

        board.makeMove(1, 3, 'X');
        assertTrue(board.checkWinner('X'), "Should detect row 1 win");
        assertFalse(board.checkWinner('O'), "Should not detect win for other player");
    }

    @Test
    @DisplayName("checkWinner should detect row 2 win")
    void testCheckWinnerRow2() {
        board.makeMove(2, 1, 'O');
        board.makeMove(2, 2, 'O');
        board.makeMove(2, 3, 'O');
        assertTrue(board.checkWinner('O'), "Should detect row 2 win");
        assertFalse(board.checkWinner('X'), "Should not detect win for other player");
    }

    @Test
    @DisplayName("checkWinner should detect row 3 win")
    void testCheckWinnerRow3() {
        board.makeMove(3, 1, 'X');
        board.makeMove(3, 2, 'X');
        board.makeMove(3, 3, 'X');
        assertTrue(board.checkWinner('X'), "Should detect row 3 win");
    }

    // Test checkWinner - column wins
    @Test
    @DisplayName("checkWinner should detect column 1 win")
    void testCheckWinnerColumn1() {
        board.makeMove(1, 1, 'X');
        board.makeMove(2, 1, 'X');
        assertFalse(board.checkWinner('X'), "Should not win with incomplete column");

        board.makeMove(3, 1, 'X');
        assertTrue(board.checkWinner('X'), "Should detect column 1 win");
    }

    @Test
    @DisplayName("checkWinner should detect column 2 win")
    void testCheckWinnerColumn2() {
        board.makeMove(1, 2, 'O');
        board.makeMove(2, 2, 'O');
        board.makeMove(3, 2, 'O');
        assertTrue(board.checkWinner('O'), "Should detect column 2 win");
    }

    @Test
    @DisplayName("checkWinner should detect column 3 win")
    void testCheckWinnerColumn3() {
        board.makeMove(1, 3, 'X');
        board.makeMove(2, 3, 'X');
        board.makeMove(3, 3, 'X');
        assertTrue(board.checkWinner('X'), "Should detect column 3 win");
    }

    // Test checkWinner - diagonal wins
    @Test
    @DisplayName("checkWinner should detect top-left to bottom-right diagonal win")
    void testCheckWinnerDiagonal1() {
        board.makeMove(1, 1, 'X');
        board.makeMove(2, 2, 'X');
        assertFalse(board.checkWinner('X'), "Should not win with incomplete diagonal");

        board.makeMove(3, 3, 'X');
        assertTrue(board.checkWinner('X'), "Should detect top-left to bottom-right diagonal win");
    }

    @Test
    @DisplayName("checkWinner should detect top-right to bottom-left diagonal win")
    void testCheckWinnerDiagonal2() {
        board.makeMove(1, 3, 'O');
        board.makeMove(2, 2, 'O');
        assertFalse(board.checkWinner('O'), "Should not win with incomplete diagonal");

        board.makeMove(3, 1, 'O');
        assertTrue(board.checkWinner('O'), "Should detect top-right to bottom-left diagonal win");
    }

    // Test checkWinner - no winner
    @Test
    @DisplayName("checkWinner should return false when no winner exists")
    void testCheckWinnerNoWinner() {
        assertFalse(board.checkWinner('X'), "Empty board should have no winner");
        assertFalse(board.checkWinner('O'), "Empty board should have no winner");

        // Add some moves but no winning combination
        board.makeMove(1, 1, 'X');
        board.makeMove(1, 2, 'O');
        board.makeMove(2, 1, 'O');
        board.makeMove(2, 2, 'X');

        assertFalse(board.checkWinner('X'), "Should not detect win when none exists");
        assertFalse(board.checkWinner('O'), "Should not detect win when none exists");
    }

    // Test isFull - empty board
    @Test
    @DisplayName("isFull should return false for empty board")
    void testIsFullEmptyBoard() {
        assertFalse(board.isFull(), "Empty board should not be full");
    }

    // Test isFull - partially filled board
    @Test
    @DisplayName("isFull should return false for partially filled board")
    void testIsFullPartiallyFilled() {
        board.makeMove(1, 1, 'X');
        assertFalse(board.isFull(), "Board with 1 move should not be full");

        board.makeMove(1, 2, 'O');
        board.makeMove(1, 3, 'X');
        board.makeMove(2, 1, 'O');
        assertFalse(board.isFull(), "Board with 4 moves should not be full");

        // Fill 8 out of 9 positions
        board.makeMove(2, 2, 'X');
        board.makeMove(2, 3, 'O');
        board.makeMove(3, 1, 'X');
        board.makeMove(3, 2, 'O');
        assertFalse(board.isFull(), "Board with 8 moves should not be full");
    }

    // Test isFull - completely filled board
    @Test
    @DisplayName("isFull should return true for completely filled board")
    void testIsFullCompleteBoard() {
        // Fill entire board
        board.makeMove(1, 1, 'X');
        board.makeMove(1, 2, 'O');
        board.makeMove(1, 3, 'X');
        board.makeMove(2, 1, 'O');
        board.makeMove(2, 2, 'X');
        board.makeMove(2, 3, 'O');
        board.makeMove(3, 1, 'X');
        board.makeMove(3, 2, 'O');
        board.makeMove(3, 3, 'X');

        assertTrue(board.isFull(), "Completely filled board should be full");
    }

    // Test complete game scenario
    @Test
    @DisplayName("Complete game scenario - X wins")
    void testCompleteGameXWins() {
        board.makeMove(1, 1, 'X'); // X
        board.makeMove(1, 2, 'O'); // O
        board.makeMove(2, 1, 'X'); // X
        board.makeMove(2, 2, 'O'); // O
        board.makeMove(3, 1, 'X'); // X wins (column 1)

        assertTrue(board.checkWinner('X'), "X should win with column 1");
        assertFalse(board.checkWinner('O'), "O should not win");
        assertFalse(board.isFull(), "Board should not be full");
    }

    @Test
    @DisplayName("Complete game scenario - Draw")
    void testCompleteGameDraw() {
        // Create a draw scenario
        board.makeMove(1, 1, 'X');
        board.makeMove(1, 2, 'O');
        board.makeMove(1, 3, 'X');
        board.makeMove(2, 1, 'O');
        board.makeMove(2, 2, 'X');
        board.makeMove(2, 3, 'O');
        board.makeMove(3, 1, 'O');
        board.makeMove(3, 2, 'X');
        board.makeMove(3, 3, 'O');

        assertFalse(board.checkWinner('X'), "X should not win in draw");
        assertFalse(board.checkWinner('O'), "O should not win in draw");
        assertTrue(board.isFull(), "Board should be full in draw");
    }

    // Test edge cases
    @Test
    @DisplayName("Multiple calls to checkWinner should be consistent")
    void testCheckWinnerConsistency() {
        board.makeMove(1, 1, 'X');
        board.makeMove(1, 2, 'X');
        board.makeMove(1, 3, 'X');

        assertTrue(board.checkWinner('X'), "First check should detect win");
        assertTrue(board.checkWinner('X'), "Second check should still detect win");
        assertTrue(board.checkWinner('X'), "Third check should still detect win");
    }

    @Test
    @DisplayName("Display method should not throw exception")
    void testDisplayNoException() {
        assertDoesNotThrow(() -> board.display(), "Display should not throw exception on empty board");

        board.makeMove(1, 1, 'X');
        board.makeMove(2, 2, 'O');
        assertDoesNotThrow(() -> board.display(), "Display should not throw exception with moves");
    }
}
