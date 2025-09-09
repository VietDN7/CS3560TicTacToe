package edu.cpp.tictactoe;

import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {
        System.out.println("Tic-Tac-Toe");
        System.out.println("You are X, the computer is O");
        System.out.println("Enter moves as: row col (0-based indices) or 'undo'");

        Scanner scanner = new Scanner(System.in);

        //Ask user which AI they want to play against
        System.out.println("Choose your opponent:");
        System.out.println("1. Random AI");
        System.out.println("2. Smart AI");
        System.out.print("Enter 1 or 2: ");

        int choice = 1;
        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
        }

        //Create a 3x3 board
        Board board = new Board(3);

        Player human = new HumanPlayer(Mark.X);
        Player ai;
        if (choice == 2) {
            ai = new SmartAIPlayer(Mark.O);
            System.out.println("You are playing against Smart AI");
        } else {
            ai = new RandomAIPlayer(Mark.O);
            System.out.println("You are playing against Random AI");
        }

        Game game = new Game(board, human, ai);
        game.run();
    }
}
