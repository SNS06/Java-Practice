
import java.util.Scanner;
public class Tic_Tac_Toe_Game {
    public static void main(String[] args)throws Exception{
        char[][] board=new char[3][3];
        for(int row=0;row<board.length;row++){
            for(int col=0;col<board[row].length;col++){
                board[row][col]=' ';
            }
        }


        Scanner s=new Scanner(System.in);
        char player='X';
        boolean gameOver=false;
        boolean boardFull=false;
        try{
             //check if the board is full or not and the game is over with any of the winner
        while(!boardFull(board)&&!gameOver){
            //print board for each elekment 
            printBoard(board);
    

          System.out.println("Player "+player+" enter: ");
          int a=s.nextInt();
            int b=s.nextInt();
            if(board[a][b]==' '){
                //then we cann insert the element 
                board[a][b]=player;
                gameOver=haveWon(board,player);
            }
            else{
                System.out.println("Invalid move! try Again");
            }
             
            //check if the game was over or not
            if(gameOver){
                System.out.println("Player "+player+" has Won");
                System.out.println("Congratulations for the Player"+player);
                
            }
            else{

                //give chance to other player to play bcz tw  player play alternately
                /*if(player=='X'){
                    player='O';
                }
                else{
                    player='X';
                }*/
                //Instead write like in shortcut
                player=(player=='X'?'0':'X');

            }

        }
        if(boardFull(board)){
            printBoard(board);
            countWhoWin(board);
            
        }
        }
        catch(ArrayIndexOutOfBoundsException ae){
           System.out.println("Enter a range of 3X3 matrix");
        }
    }

    static boolean haveWon(char[][] board,char player){
        //check for rows if all the rows have same player then the game is over and that player won
        for(int row=0;row<board.length;row++){
            if(board[row][0]==player&&board[row][1]==player&&board[row][2]==player){
                return true;
            }
    }
    //check for cols if they are equal
    for(int col=0;col<board.length;col++){
        if(board[0][col]==player&&board[1][col]==player&&board[2][col]==player){
            return true;
        }
    
    }
    //check for diagonals if they are equal
    if(board[0][2]==player&&board[1][1]==player&&board[2][0]==player){
          return true;
    }
    if(board[0][0]==player&&board[1][1]==player&&board[2][2]==player){
        return true;
  }
    return false;

    
    }
    //for printing the board
    static  void printBoard(char[][] board){

        for(int row=0;row<board.length;row++){
            for(int col=0;col<board[row].length;col++){
                System.out.print(board[row][col]+" |");
            }
            System.out.println();
        }
     
    }
    static boolean boardFull(char[][] board){
        
        for(int row=0;row<board.length;row++){
            for(int col=0;col<board[row].length;col++){
                if(board[row][col]==' '){
                   return false;
                }
                
                
            }
            
        }
        return true;
       
    }
    static void countWhoWin(char[][] board){
        int c1=0;
        int c2=0;
        for(int row=0;row<board.length;row++){
            for(int col=0;col<board[row].length;col++){
                if(board[row][col]=='X'){
                   c1++;
                }
                else{
                    c2++;
                }
                
            }
    }
    if(c1>c2){
        System.out.println("player X has more points and he won");
    }
    else if(c1<c2){
        System.out.println("player 0 has more points and he won");
    }
    else{
        System.out.println("player X,0 has same points and both won");
    }
}
}
