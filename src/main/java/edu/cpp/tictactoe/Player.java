package edu.cpp.tictactoe;

public abstract class Player {
    protected final Mark mark;

    public Player(Mark mark) {
        if (mark == null || mark == Mark.EMPTY) {
            throw new IllegalArgumentException("Player must have a valid mark (X or O)");
        }
        this.mark = mark;
    }

    public Mark getMark() {
        return mark;
    }

    public abstract Move nextMove(Board board);
}
