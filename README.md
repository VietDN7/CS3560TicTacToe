# Tic-Tac-Toe (CS 3560 – Encapsulation & Inheritance)

## Design Rationale
- **Encapsulation**
    - `Board` hides its internal `grid` and `history` (a `Deque<Move>`).
    - All moves go through `place(Move)`, which enforces rules (bounds, empty cell).
    - `undo()` manipulates only the internal stack; no direct access is exposed.

- **Inheritance & Polymorphism**
    - Abstract `Player` defines `nextMove(Board)`.
    - Subclasses: `HumanPlayer`, `RandomAIPlayer`, `SmartAIPlayer`.
    - `Game` interacts only with `Player`, so it doesn’t care which subtype is used.

- **Extensions implemented**
    1. **SmartAIPlayer**: blocks opponent wins, takes center/corners, otherwise fills a side.
    2. **Undo stack**: supports undoing the last move.

- **Separation of Concerns**
    - Model (`Board`, `Move`, `Mark`) contains no UI.
    - Input is handled in `HumanPlayer`.
    - `ConsoleApp` is the only entry point that wires components together.

## UML Sketch
![UML class diagram for Tic-Tac-Toe Java project](tictactoeuml.png)

## How to Run
1. Clone the repository.
2. Run `src/main/java/edu/cpp/tictactoe/ConsoleApp.java`.

### Gameplay
- Human is **X**, computer is **O**.
- On startup, you choose:
    - `1` → Random AI
    - `2` → Smart AI
- Enter moves as `row col` (0-based).
- Enter `undo` to revert your last move.

## Test Results
Tests live in `src/test/java/edu/cpp/tictactoe/`.

- **BoardTest** covers:
    - Valid placement
    - Rejecting occupied cells
    - Row/column/diagonal wins
    - Draw detection
    - Undo restoring empty cell

- **GameTest** uses a `ScriptedPlayer` to simulate full games:
    - X wins via scripted moves
    - Draw via scripted moves

All tests run and **pass** under JUnit 5.

## Reflection
- **Where did encapsulation prevent bugs?**  
  By keeping the `Board`’s grid private and requiring all moves to go through `place(Move)`, invalid actions (like overwriting a cell or placing out of bounds) are consistently caught in one place instead of scattered throughout the code. This reduced errors and simplified debugging.

- **Why inheritance here (vs. strategy/composition)?**  
  Using inheritance made it natural to treat all players as the same abstract type, while allowing different move-generation behaviors (`HumanPlayer`, `RandomAIPlayer`, `SmartAIPlayer`). This kept the game loop simple and polymorphic, without needing conditionals to check which kind of player was being used.

- **What would you refactor if the rules changed to 4-in-a-row on a 5×5 board?**  
  I would generalize the win-checking logic in `Board` so the required line length is configurable instead of hardcoded to 3. The methods that check rows, columns, and diagonals could be adapted to scan for “k in a row,” making the game flexible for different board sizes and rules.  
~~~~