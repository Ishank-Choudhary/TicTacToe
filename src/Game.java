import java.util.Random;
import java.util.Scanner;

public class Game {

    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner sc;

    public Game() {
        sc = new Scanner(System.in);
        board = new Board();
        initializePlayers();

        Random random = new Random();
        currentPlayer = random.nextBoolean() ? player1 : player2;
    }

    public void initializePlayers() {

        System.out.println("Enter the name of Player1: ");
        String name1 = sc.nextLine();

        System.out.println("Enter the name of Player2: ");
        String name2 = sc.nextLine();

        char symbol;

        while (true) {
            System.out.print(name1 + ", choose X or O: ");
            symbol = sc.next().charAt(0);
            symbol = Character.toUpperCase(symbol);

            if (symbol == 'X' || symbol == 'O') {
                break;
            } else {
                System.out.println("Invalid input! Please enter X or O.");
            }
        }

        sc.nextLine(); // clear buffer

        player1 = new Player(name1, symbol);
        char otherSymbol = (symbol == 'X') ? 'O' : 'X';
        player2 = new Player(name2, otherSymbol);
    }

    public void start() {

        while (true) {

            board.display();
            System.out.println("\n" + currentPlayer.name + "'s turn (" + currentPlayer.symbol + ")");

            System.out.print("Enter position (1-9): ");
            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Choose between 1 and 9.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            boolean success = board.makeMove(row, col, currentPlayer.symbol);

            if (!success) {
                System.out.println("Cell already occupied! Try again.");
                continue;
            }

            char winner = board.decideWinner(); // this will be called everytime a symbol is entered.

            if (winner != ' ') {
                board.display();
                System.out.println("\nWinner is: " + currentPlayer.name);
                break;
            }

            switchPlayer();
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
}
