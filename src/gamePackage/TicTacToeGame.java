package gamePackage;

import java.util.Arrays;

// This class handles the game logic such as board display and winner checking
public class TicTacToeGame {

    // Stores the 3x3 game board values
    static String[] board;

    // Stores the current player's turn (X or O)
    static String currentTurn;

    // This method checks if a player has won or if the game is a draw
    static String checkWinner() {

        // All possible winning positions (rows, columns, diagonals)
        int[][] winPatterns = {
                {0, 1, 2}, // first row
                {3, 4, 5}, // second row
                {6, 7, 8}, // third row
                {0, 3, 6}, // first column
                {1, 4, 7}, // second column
                {2, 5, 8}, // third column
                {0, 4, 8}, // left diagonal
                {2, 4, 6}  // right diagonal
        };

        // Loop through each winning pattern
        for (int[] pattern : winPatterns) {

            // Combine three board positions to form a line
            String line = board[pattern[0]] + board[pattern[1]] + board[pattern[2]];

            // Check if X wins
            if (line.equals("XXX")) {
                return "X";
            }

            // Check if O wins
            if (line.equals("OOO")) {
                return "O";
            }
        }

        // Check if there are still empty slots left
        for (int i = 0; i < 9; i++) {
            if (Arrays.asList(board).contains(String.valueOf(i + 1))) {
                return null; // Game continues
            }
        }

        // If no winner and no empty slots, it's a draw
        return "draw";
    }

    // This method prints the TicTacToe board
    static void printBoard() {

        // Print first row
        System.out.println("\n|---|---|---|");
        System.out.println("| " + board[0] + " | " + board[1] + " | " + board[2] + " |");
        System.out.println("|---|---|---|");

        // Print second row
        System.out.println("| " + board[3] + " | " + board[4] + " | " + board[5] + " |");
        System.out.println("|---|---|---|");

        // Print third row
        System.out.println("| " + board[6] + " | " + board[7] + " | " + board[8] + " |");
        System.out.println("|---|---|---|");
    }
}

