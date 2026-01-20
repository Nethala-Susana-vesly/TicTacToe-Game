import java.util.Scanner;

/*
 * Tic Tac Toe Game
 * ----------------
 * Command line based two-player Tic Tac Toe game.
 * Player 1 -> X
 * Player 2 -> O
 */

public class TicTacToe {

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== TIC TAC TOE GAME =====");
        System.out.println("Player 1 : X");
        System.out.println("Player 2 : O");
        System.out.println("Enter row and column (0, 1 or 2)");
        System.out.println("----------------------------");

        boolean playAgain;

        do {
            initializeBoard();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("Thanks for playing!");
        sc.close();
    }

    // Initialize empty board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Main game logic
    static void playGame() {
        char currentPlayer = 'X';
        boolean gameEnded = false;

        while (!gameEnded) {
            displayBoard();
            playerMove(currentPlayer);

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (isBoardFull()) {
                displayBoard();
                System.out.println("😐 Game Draw!");
                gameEnded = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Display board
    static void displayBoard() {
        System.out.println();
        System.out.println("Current Board:");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print("| " + board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("   0   1   2");
        System.out.println();
    }

    // Player input
    static void playerMove(char player) {
        int row, col;

        while (true) {
            System.out.println("Player " + player + "'s turn");
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter column: ");
            col = sc.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                if (board[row][col] == ' ') {
                    board[row][col] = player;
                    break;
                } else {
                    System.out.println("❌ Cell already occupied. Try again.");
                }
            } else {
                System.out.println("❌ Invalid input. Row and Column must be 0, 1 or 2.");
            }
        }
    }

    // Check winner
    static boolean checkWinner(char player) {

        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Ask to play again
    static boolean askPlayAgain() {
        System.out.print("Do you want to play again? (y/n): ");
        char choice = sc.next().charAt(0);
        return choice == 'y' || choice == 'Y';
    }
}
