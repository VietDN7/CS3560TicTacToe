package edu.cpp.tictactoe;

import java.util.Optional;

public class SmartAIPlayer extends Player {
    private final Mark opponentMark;

    public SmartAIPlayer(Mark mark) {
        super(mark);
        this.opponentMark = (mark == Mark.X) ? Mark.O : Mark.X;
    }

    @Override
    public Move nextMove(Board board) {
        int size = board.getSize();

        //Winning move
        Move winningMove = findWinningMove(board, mark);
        if (winningMove != null) return winningMove;

        //Block opponent
        Move blockMove = findWinningMove(board, opponentMark);
        if (blockMove != null) return blockMove;

        //Take center
        int center = size / 2;
        if (size % 2 == 1 && board.getCell(center, center) == Mark.EMPTY) {
            return new Move(center, center, mark);
        }

        //Take a corner
        int[][] corners = {{0,0}, {0,size-1}, {size-1,0}, {size-1,size-1}};
        for (int[] corner : corners) {
            if (board.getCell(corner[0], corner[1]) == Mark.EMPTY) {
                return new Move(corner[0], corner[1], mark);
            }
        }

        //Take any side
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c) == Mark.EMPTY) {
                    return new Move(r, c, mark);
                }
            }
        }

        throw new IllegalStateException("No valid moves available");
    }

    private Move findWinningMove(Board board, Mark checkMark) {
        int size = board.getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c) == Mark.EMPTY) {
                    Move testMove = new Move(r, c, checkMark);
                    board.place(testMove);
                    Optional<Mark> winner = board.winner();
                    board.undo();
                    if (winner.isPresent() && winner.get() == checkMark) {
                        return new Move(r, c, mark);
                    }
                }
            }
        }
        return null;
    }
}
