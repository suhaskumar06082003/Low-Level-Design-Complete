import java.util.*;




class Board{
    char[][] board;
    public Board(){
        board = new char[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j] = ' ';
            }
        }
    }
    public void displayBoard(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(board[i][j]);
                if(j<2) System.out.print("|");
            }
            System.out.println();
            if(i<2) System.out.println("-----");
        }
    }
}



 class Player{
    char symbol;
    public Player(char symbol){
        this.symbol = symbol;
    }
    public char getSymbol(){
        return symbol;
    }
}


 class Game{
    Board board;
    Player player1;
    Player player2;
    Player currentPlayer;
    
    public Game(){
        board = new Board();
        player1 = new Player('X');
        player2 = new Player('O');
        currentPlayer = player1;
    }


    public void switchPlayer(){
        if(currentPlayer == player1){
            currentPlayer = player2;
        } else {
            currentPlayer = player1;
        }
    }

    public boolean checkWin(){
        char sym = currentPlayer.getSymbol();
        for(int i=0;i<3;i++){
            if(board.board[i][0] == sym && board.board[i][1] == sym && board.board[i][2] == sym) return true;
            if(board.board[0][i] == sym && board.board[1][i] == sym && board.board[2][i] == sym) return true;
        }
        if(board.board[0][0] == sym && board.board[1][1] == sym && board.board[2][2] == sym) return true;
        if(board.board[0][2] == sym && board.board[1][1] == sym && board.board[2][0] == sym) return true;
        return false;
    }

    public boolean checkDraw(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board.board[i][j] == ' ') return false;
            }
        }
        return true;
    }
    
    public void play(){

        	Scanner sc = new Scanner(System.in);
            while(true){
                board.displayBoard();
                System.out.println("Player " + currentPlayer.getSymbol() + ", enter your move (row and column): ");
                int row = sc.nextInt();
                int col = sc.nextInt();
                if(board.board[row][col] == ' '){
                    board.board[row][col] = currentPlayer.getSymbol();
                    if(checkWin()){
                        board.displayBoard();
                        System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                        break;
                    }
                    if(checkDraw()){
                        board.displayBoard();
                        System.out.println("It's a draw!");
                        break;
                    }
                    switchPlayer();
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }
            sc.close();
        
    }
}


class PlayingPiece{
    char symbol;
    public PlayingPiece(char symbol){
        this.symbol = symbol;
    }
    public char getSymbol(){
        return symbol;
    }
}




public class Tiktactoe{
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
