class Tictactoe {
    char[][] board ;
    public Tictactoe() {
        board = new char[3][3];
        initboard();
    }
    void initboard()
    {
        for (i=0;i<board.length;i++)
        {
            for (j=0;j<board[i].length;j++)
            {
                board[i][j] = ' ' ;
            }
            
        }
    }
    
    void disboard() 
     {System.out.println("--------------");
        for (i=0;i<board.length;i++)
        {System.out.print("|");
            for (j=0;j<board[i].length;j++)
            {
               System.out.print( board[i][j]  +  "|") ;
            }
            System.out.println();
            System.out.print("-----------------");
        } 
     }
}













public class Game {
    public static void main (String [] args) {
        Tictactoe t= new Tictactoe();
        t.disboard();
        
    } 
}
    
    