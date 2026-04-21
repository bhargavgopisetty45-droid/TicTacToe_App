package org.example;
public class TicTacToe_uc5 {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    public static void main(String[] args) {

        System.out.println(isValidMove(1, 1));

        board[1][1] = 'X';

        System.out.println(isValidMove(1, 1));
        System.out.println(isValidMove(3, 0));
        System.out.println(isValidMove(-1, 2));
    }

    static boolean isValidMove(int row, int col) {


        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            return false;
        }

        return true;
    }
}
