package edu.cpp.tictactoe;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    static class ScriptedPlayer extends Player {
        private final Move[] moves;
        private int index = 0;

        ScriptedPlayer(Mark mark, Move... moves) {
            super(mark);
            this.moves = moves;
        }

        @Override
        public Move nextMove(Board board) {
            if (index >= moves.length) {
                throw new IllegalStateException("ScriptedPlayer has no more moves (index=" + index + ")");
            }
            return moves[index++];
        }
    }

    @Test
    void xWinsWithScriptedPlayers() {
        Board b = new Board(3);
        Player x = new ScriptedPlayer(Mark.X,
                new Move(0, 0, Mark.X),
                new Move(0, 1, Mark.X),
                new Move(0, 2, Mark.X));
        Player o = new ScriptedPlayer(Mark.O,
                new Move(1, 0, Mark.O),
                new Move(1, 1, Mark.O));
        Game g = new Game(b, x, o);
        g.run();
        assertEquals(Optional.of(Mark.X), b.winner());
    }

    @Test
    void drawGameWithScriptedPlayers() {
        Board b = new Board(3);

        Player x = new ScriptedPlayer(Mark.X,
                new Move(0,0,Mark.X), // X1
                new Move(1,0,Mark.X), // X2
                new Move(0,2,Mark.X), // X3
                new Move(1,1,Mark.X), // X4
                new Move(2,1,Mark.X)  // X5
        );

        Player o = new ScriptedPlayer(Mark.O,
                new Move(0,1,Mark.O), // O1
                new Move(1,2,Mark.O), // O2
                new Move(2,0,Mark.O), // O3
                new Move(2,2,Mark.O)  // O4
        );

        Game g = new Game(b, x, o);
        g.run();

        assertTrue(b.isFull(), "Board should be full at end of scripted draw game");
        assertEquals(Optional.empty(), b.winner(), "There should be no winner in a draw");
    }
}
