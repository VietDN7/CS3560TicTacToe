package edu.cpp.tictactoe;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    void placeValidMove() {
        Board b = new Board(3);
        Move m = new Move(0, 0, Mark.X);
        b.place(m);
        assertEquals(Mark.X, b.getCell(0, 0));
    }

    @Test
    void rejectMoveOnOccupiedCell() {
        Board b = new Board(3);
        b.place(new Move(0, 0, Mark.X));
        assertThrows(IllegalArgumentException.class,
                () -> b.place(new Move(0, 0, Mark.O)));
    }

    @Test
    void rowWinDetected() {
        Board b = new Board(3);
        b.place(new Move(0, 0, Mark.X));
        b.place(new Move(1, 0, Mark.O));
        b.place(new Move(0, 1, Mark.X));
        b.place(new Move(1, 1, Mark.O));
        b.place(new Move(0, 2, Mark.X));
        assertEquals(Optional.of(Mark.X), b.winner());
    }

    @Test
    void colWinDetected() {
        Board b = new Board(3);
        b.place(new Move(0, 0, Mark.O));
        b.place(new Move(0, 1, Mark.X));
        b.place(new Move(1, 0, Mark.O));
        b.place(new Move(1, 1, Mark.X));
        b.place(new Move(2, 0, Mark.O));
        assertEquals(Optional.of(Mark.O), b.winner());
    }

    @Test
    void diagonalWinDetected() {
        Board b = new Board(3);
        b.place(new Move(0, 0, Mark.X));
        b.place(new Move(0, 1, Mark.O));
        b.place(new Move(1, 1, Mark.X));
        b.place(new Move(2, 0, Mark.O));
        b.place(new Move(2, 2, Mark.X));
        assertEquals(Optional.of(Mark.X), b.winner());
    }

    @Test
    void drawDetected() {
        Board b = new Board(3);
        b.place(new Move(0,0, Mark.X));
        b.place(new Move(0,1, Mark.O));
        b.place(new Move(0,2, Mark.X));
        b.place(new Move(1,0, Mark.O));
        b.place(new Move(1,1, Mark.X));
        b.place(new Move(1,2, Mark.O));
        b.place(new Move(2,0, Mark.O));
        b.place(new Move(2,1, Mark.X));
        b.place(new Move(2,2, Mark.O));

        assertTrue(b.isFull(), "Board should be full");
        assertEquals(Optional.empty(), b.winner(), "There should be no winner in a draw");
    }

    @Test
    void undoRestoresEmptyCell() {
        Board b = new Board(3);
        Move m = new Move(0, 0, Mark.X);
        b.place(m);
        assertEquals(Mark.X, b.getCell(0, 0));
        b.undo();
        assertEquals(Mark.EMPTY, b.getCell(0, 0));
    }
}
