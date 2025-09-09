package edu.cpp.tictactoe;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(Mark mark) {
        super(mark);
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Move nextMove(Board board) {
        int row, col;

        while (true) {
            System.out.printf("Player %s, enter row and col (0-%d): ",
                    getMark(), board.getSize() - 1);

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter numbers.");
                scanner.next();
                continue;
            }
            row = scanner.nextInt();

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter two numbers.");
                scanner.next();
                continue;
            }
            col = scanner.nextInt();

            try {
                if (board.getCell(row, col) == Mark.EMPTY) {
                    return new Move(row, col, getMark());
                } else {
                    System.out.println("Cell already occupied. Try again.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid cell indices. Try again.");
            }
        }
    }
}
