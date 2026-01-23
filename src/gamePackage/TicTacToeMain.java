package gamePackage;

import java.util.InputMismatchException;
import java.util.Scanner;

// This class starts the game and manages user interaction
public class TicTacToeMain {

    public static void main(String[] args) {

        // Display game title
        System.out.println("=================================");
        System.out.println("        TIC TAC TOE GAME");
        System.out.println("          GAME STARTS");
        System.out.println("=================================\n");

        // Display welcome message
        System.out.println("Welcome to the Ultimate Tic Tac Toe Challenge!");
        System.out.println("Two players. One board. One winner.");

        // Create scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Initialize the game board
        TicTacToeGame.board = new String[9];

        // Set the first turn to X
        TicTacToeGame.currentTurn = "X";

        // Variable to store winner status
        String winner = null;

        // Fill board with numbers 1 to 9
        for (int i = 0; i < 9; i++) {
            TicTacToeGame.board[i] = String.valueOf(i + 1);
        }

        // Print the initial board
        TicTacToeGame.printBoard();
        System.out.println();

        // Initialize round counter
        int roundNumber = 1;

        // Run the game loop until a winner is found
        while (winner == null) {

            try {
                // Display round number and current player's turn
                System.out.print("Round " + roundNumber + " - "  + TicTacToeGame.currentTurn + "'s turn. Enter slot number: ");

                // Read user input
                int userInput = scanner.nextInt();

                // Validate input range
                if (userInput < 1 || userInput > 9) {
                    System.out.println("Invalid slot. Please choose between 1 and 9.\n");
                    continue;
                }

                // Check if selected slot is available
                if (TicTacToeGame.board[userInput - 1].equals(String.valueOf(userInput))) {

                    // Place X or O in selected slot
                    TicTacToeGame.board[userInput - 1] = TicTacToeGame.currentTurn;

                    // Switch player turn
                    TicTacToeGame.currentTurn = TicTacToeGame.currentTurn.equals("X") ? "O" : "X";

                    // Print updated board
                    TicTacToeGame.printBoard();
                    System.out.println();

                    // Check if there is a winner
                    winner = TicTacToeGame.checkWinner();

                    // Increment round number
                    roundNumber++;

                } else {
                    // Slot already occupied
                    System.out.println("Slot already taken. Try again.\n");
                }

            } catch (InputMismatchException e) {
                // Handle non-numeric input
                System.out.println("Invalid input. Please enter a number.\n");
                scanner.nextLine(); // Clear invalid input
            }
        }

        // Display final game result
        if (winner.equals("draw")) {
            System.out.println("It's a draw! Well played both players.");
        } else {
            System.out.println("Congratulations! " + winner + " won the game!");
        }

        // Display game over message
        System.out.println("\n========== GAME OVER ==========");

        // Close the scanner
        scanner.close();
    }
}
