public class Board {

    private static final int SIZE = 3;
    char[][] board = new char[SIZE][SIZE];
    char match=' ';

    // Filled the board with the empty char spaces
    public Board() {
        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
               this.board[i][j] = ' ';
            }
        }
    }
    //we need to display the board everytime we will make some change to the board
    public void display(){
        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                System.out.print(board[i][j]);
                if(j<SIZE-1){
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if(i<SIZE-1){
                System.out.println("---------");
            }
        }
    }
    // we have to insert the data in the board if it is valid input
    public boolean makeMove(int row, int col, char symbol){

        if(row<0 || row>=SIZE || col<0 || col >=SIZE){
            return false;
        }
        if(board[row][col] != ' '){
            return false;
        }

        board[row][col] = symbol;
        return true;

    }
    // deciding winner
    public char decideWinner(){
        int isWinRows = 0;
        int isWinColumn = 0;

        // checking rows
        for (int i = 0; i < SIZE; i++) {

            match = board[i][0];

            if (match == ' ') continue;

            isWinRows = 1;

            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] != match) {
                    isWinRows = 0;
                    break;
                }
            }

            if (isWinRows == 1) {
                return match;
            }
        }

        // checking columns
        for (int i = 0; i < SIZE; i++) {

            match = board[0][i];

            if (match == ' ') continue;

            isWinColumn = 1;

            for (int j = 0; j < SIZE; j++) {
                if (board[j][i] != match) {
                    isWinColumn = 0;
                    break;
                }
            }

            if (isWinColumn == 1) {
                return match;
            }
        }

        // Checking diagonals
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' ';

    }
}
