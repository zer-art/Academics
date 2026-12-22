package AdvanceConcepts;

public class sudoku {

    public static boolean isSafe(char[][] board, int row, int col,int num) {
        // row &  col 
        for(int i = 0 ; i< board.length ;i++ ){ 
            if (board[i][col] ==  (char)(num + '0')){ 
                return false ;
            }
            if (board[row][i] ==  (char)(num + '0')){ 
                return false ;
            }
        }
        //grid 
        int sr = (row/3)*3;
        int sc = (col/3)*3 ;
        for (int i = sr ; i <sr +3 ; i++){
            for (int j = sc ;  j<sc +3 ; j++){
                if (board[i][j] == (char)(num + '0')){
                    return false ;
                }
            }
        }
        return true ; 
    }

    public static boolean helper(char[][]board , int row , int col) {
        if (row == board.length){ 
            return true;
        }
        int newRow = 0 ;
        int newCol = 0 ;
        if(col != board.length-1){
            newRow = row ;
            newCol = col +  1 ;
        }else{
            newRow = row + 1 ;
            newCol = 0 ;
        }
        if(board[row][col] != '.'){
            if(helper(board, newRow, newCol)) {
                return true ;
            }
        }else{ 
            for (int i =1 ; i<10; i++ ){ 
                if (isSafe(board,row,col,i)){
                    board[row][col] = (char) (i +'0'); // (char) (i +'0') typecasting i into character 
                    if (helper(board, newRow, newCol)){ 
                        return true ;
                    }else { 
                        board[col][row] = '.' ;
                    }
                }
            }
        }
        return false ;
        
    }
    public static void solveSudoku(char[][]board){
        helper(board, 0, 0);
    }

}
