package edu.cpp.tictactoe;

import java.util.Optional;
import java.util.Scanner;

public class Game {
    private final Board board;
    private Player currentPlayer;
    private final Player playerX;
    private final Player playerO;
    private final Scanner scanner = new Scanner(System.in);

    public Game(Board board, Player playerX, Player playerO) {
        this.board = board;
        this.playerX = playerX;
        this.playerO = playerO;
        this.currentPlayer = playerX; //X always starts
    }

    public void run() {
        while (true) {
            System.out.printf("%nCurrent board:%n");
            printBoard();

            //If current player is HumanPlayer, allow undo
            Move move;
            if (currentPlayer instanceof HumanPlayer) {
                move = getHumanInputOrUndo();
                if (move == null) {
                    board.undo().ifPresentOrElse(
                            undone -> {
                                System.out.printf("Move undone: %s at (%d,%d)%n",
                                        undone.getMark(), undone.getRow(), undone.getCol());
                                swapPlayer(); //Give turn back to the previous player
                            },
                            () -> System.out.println("No moves to undo.")
                    );
                    continue;
                }
            } else {
                //AI player move
                move = currentPlayer.nextMove(board);
            }

            //Apply the move
            try {
                board.place(move);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            //Check for winner
            Optional<Mark> maybeWinner = board.winner();
            if (maybeWinner.isPresent()) {
                printBoard();
                System.out.printf("Player %s wins!%n", maybeWinner.get());
                break;
            }

            //Check for draw
            if (board.isFull()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            swapPlayer();
        }
    }

    private Move getHumanInputOrUndo() {
        while (true) {
            System.out.printf("Player %s, enter row and col (0-%d) or 'undo': ",
                    currentPlayer.getMark(), board.getSize() - 1);

            String input = scanner.next();

            if (input.equalsIgnoreCase("undo")) {
                return null; //Signal undo
            }

            try {
                int row = Integer.parseInt(input);
                int col = scanner.nextInt();
                return new Move(row, col, currentPlayer.getMark());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                scanner.nextLine();
            }
        }
    }

    private void swapPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    private void printBoard() {
        for (int r = 0; r < board.getSize(); r++) {
            for (int c = 0; c < board.getSize(); c++) {
                System.out.print(" " + board.getCell(r, c));
                if (c < board.getSize() - 1) {
                    System.out.print(" |");
                }
            }
            System.out.println();
            if (r < board.getSize() - 1) {
                System.out.println("---+".repeat(board.getSize() - 1) + "---");
            }
        }
    }
}
