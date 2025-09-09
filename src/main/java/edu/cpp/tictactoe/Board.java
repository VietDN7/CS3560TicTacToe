package edu.cpp.tictactoe;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class Board {
    private final int size;
    private final Mark[][] grid;
    private final Deque<Move> history = new ArrayDeque<>();

    public Board(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3");
        }
        this.size = size;
        this.grid = new Mark[size][size];
        reset();
    }

    public Mark getCell(int row, int col) {
        validateIndices(row, col);
        return grid[row][col];
    }

    public void place(Move move) {
        validateIndices(move.getRow(), move.getCol());
        if (grid[move.getRow()][move.getCol()] != Mark.EMPTY) {
            throw new IllegalArgumentException("Cell is already occupied");
        }
        grid[move.getRow()][move.getCol()] = move.getMark();
        history.push(move);
    }

    public Optional<Move> undo() {
        if (history.isEmpty()) return Optional.empty();
        Move last = history.pop();
        grid[last.getRow()][last.getCol()] = Mark.EMPTY;
        return Optional.of(last);
    }

    public boolean isFull() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public Optional<Mark> winner() {
        //Check rows
        for (int r = 0; r < size; r++) {
            if (grid[r][0] != Mark.EMPTY && allEqualRow(r)) {
                return Optional.of(grid[r][0]);
            }
        }

        //Check columns
        for (int c = 0; c < size; c++) {
            if (grid[0][c] != Mark.EMPTY && allEqualCol(c)) {
                return Optional.of(grid[0][c]);
            }
        }

        //Check main diagonal
        if (grid[0][0] != Mark.EMPTY && allEqualMainDiagonal()) {
            return Optional.of(grid[0][0]);
        }

        //Check anti-diagonal
        if (grid[0][size - 1] != Mark.EMPTY && allEqualAntiDiagonal()) {
            return Optional.of(grid[0][size - 1]);
        }

        return Optional.empty();
    }

    public void reset() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = Mark.EMPTY;
            }
        }
        history.clear();
    }

    public int getSize() {
        return size;
    }

    private void validateIndices(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Invalid cell indices");
        }
    }

    private boolean allEqualRow(int r) {
        Mark first = grid[r][0];
        for (int c = 1; c < size; c++) {
            if (grid[r][c] != first) return false;
        }
        return true;
    }

    private boolean allEqualCol(int c) {
        Mark first = grid[0][c];
        for (int r = 1; r < size; r++) {
            if (grid[r][c] != first) return false;
        }
        return true;
    }

    private boolean allEqualMainDiagonal() {
        Mark first = grid[0][0];
        for (int i = 1; i < size; i++) {
            if (grid[i][i] != first) return false;
        }
        return true;
    }

    private boolean allEqualAntiDiagonal() {
        Mark first = grid[0][size - 1];
        for (int i = 1; i < size; i++) {
            if (grid[i][size - 1 - i] != first) return false;
        }
        return true;
    }
}
