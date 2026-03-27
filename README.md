# Tic-Tac-Toe Game

A simple terminal-based **Tic-Tac-Toe** game written in **Java** with **Maven**, and completely created with **GitHub Copilot** and **Claude Sonnet 4.5**.

## Project Purpose

This project was created to demonstrate proficiency with **LLM-based coding assistants** and showcase a complete **software development lifecycle**. It illustrates:

- **Development**: Building a functional application from scratch using AI-assisted coding
- **Testing**: Comprehensive unit testing with JUnit 5 achieving 100% code coverage
- **Documentation**: Clear README with usage instructions and development history
- **Packaging**: Maven-based build system with executable JAR distribution

The entire project was developed through iterative collaboration with GitHub Copilot and Claude Sonnet 4.5, with full conversation history preserved in [conversation-log.txt](conversation-log.txt).

## Features

- Two-player gameplay (X and O)
- Clean terminal interface with box-drawing characters and row/column indicators
- Flexible input: accepts "row column" with or without spaces (e.g., "1 1" or "11")
- Input validation
- Win detection for rows, columns, and diagonals
- Draw detection

## Requirements

- Java 11 or higher
- Maven 3.6 or higher

## Development History

This project includes a complete conversation log documenting its development process. See [conversation-log.txt](conversation-log.txt) for a detailed record of:

- All 9 development iterations and feature requests
- Implementation details for each change
- Design decisions and rationale
- Complete testing strategy (47 tests, 100% coverage)
- Evolution from basic game to production-ready application with full test coverage

**Summary**: The conversation log traces the development journey from initial project creation through multiple enhancements including: row/column input format, UI improvements, comprehensive unit testing with JUnit 5, Maven build automation, JaCoCo code coverage integration (85% minimum threshold), and complete documentation. The final result is a fully functional, well-tested tic-tac-toe game with 100% code coverage across all metrics.

## How to Build

Compile the project:

```bash
mvn clean compile
```

## How to Test

Run all unit tests with code coverage:

```bash
mvn clean test
```

This will:

- Execute all unit tests
- Generate JaCoCo code coverage reports
- Display coverage summary in the console
- Create detailed HTML coverage reports in `target/site/jacoco/index.html`

View the coverage report:

```bash
open target/site/jacoco/index.html
```

Or on Linux:

```bash
xdg-open target/site/jacoco/index.html
```

## How to Package

Create an executable JAR file:

```bash
mvn clean package
```

This will:

- Compile the project
- Run all tests with coverage
- Create an executable JAR in `target/tic-tac-toe-1.0-SNAPSHOT.jar`

## How to Run

### Option 1: Using Maven (Development)

```bash
mvn exec:java
```

### Option 2: Using the Executable JAR (Production)

After packaging:

```bash
java -jar target/tic-tac-toe-1.0-SNAPSHOT.jar
```

## Maven Command Reference

| Command                                         | Description                              |
| ----------------------------------------------- | ---------------------------------------- |
| `mvn clean compile`                             | Compile the source code                  |
| `mvn clean test`                                | Run tests with JaCoCo coverage           |
| `mvn clean package`                             | Compile, test, and create executable JAR |
| `mvn clean package -DskipTests`                 | Create JAR without running tests         |
| `mvn exec:java`                                 | Run the game directly (development mode) |
| `java -jar target/tic-tac-toe-1.0-SNAPSHOT.jar` | Run the executable JAR                   |

## Code Coverage

The project uses JaCoCo for code coverage analysis with comprehensive test coverage:

### Coverage Summary

| Metric       | Coverage |
| ------------ | -------- |
| **Lines**    | 100%     |
| **Branches** | 100%     |
| **Methods**  | 100%     |
| **Classes**  | 100%     |

### Coverage by Class

| Class                | Line Coverage      | Branch Coverage       | Method Coverage    |
| -------------------- | ------------------ | --------------------- | ------------------ |
| `Board.java`         | 100% (64/64 lines) | 100% (24/24 branches) | 100% (7/7 methods) |
| `TicTacToeGame.java` | 100% (58/58 lines) | 100% (18/18 branches) | 100% (4/4 methods) |

### Test Statistics

- **Total Tests**: 47
- **Test Classes**: 2 (BoardTest, TicTacToeGameTest)
- **Status**: ✅ All tests passing
- **Minimum Threshold**: 85% line coverage (build fails if below)

### Viewing Coverage Reports

After running `mvn test`, view the detailed HTML report:

```bash
open target/site/jacoco/index.html
```

Or on Linux:

```bash
xdg-open target/site/jacoco/index.html
```

The report includes:

- Line-by-line coverage highlighting
- Branch coverage analysis
- Complexity metrics
- Coverage trends

## How to Play

1. The game displays a 3x3 grid with row numbers (1-3) on the left and column numbers (1-3) on top
2. Players take turns entering their move as row and column coordinates
3. Input can be with or without a space: "1 1" or "11" (both mean row 1, column 1)
4. Player X goes first, followed by Player O
5. The first player to get three in a row (horizontal, vertical, or diagonal) wins
6. If all positions are filled without a winner, the game is a draw

## Game Board Layout

```
    1   2   3
  ╔═══╦═══╦═══╗
1 ║   ║   ║   ║
  ╠═══╬═══╬═══╣
2 ║   ║   ║   ║
  ╠═══╬═══╬═══╣
3 ║   ║   ║   ║
  ╚═══╩═══╩═══╝
```

## Example Game

```
Player X's turn
Enter row and column (e.g., '1 1' or '11'): 2 2

Player O's turn
Enter row and column (e.g., '1 1' or '11'): 11

...and so on
```
