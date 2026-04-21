package org.example;
import java.util.Random;

public class TicTacToe_uc2 {

    public static void main(String[] args) {

        String player1 = "Player 1";
        String player2 = "Player 2";

        // Random number generation (0 or 1)
        Random random = new Random();
        int toss = random.nextInt(2);

        // Game state variables
        String currentPlayer;
        char player1Symbol;
        char player2Symbol;

        // Conditional logic
        if (toss == 0) {
            currentPlayer = player1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = player2;
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        // Output results
        System.out.println("Toss Result:");
        System.out.println(currentPlayer + " will go first!");

        System.out.println("Symbol Assignment:");
        System.out.println(player1 + ": " + player1Symbol);
        System.out.println(player2 + ": " + player2Symbol);
    }
}