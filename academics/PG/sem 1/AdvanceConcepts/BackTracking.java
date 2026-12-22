package AdvanceConcepts;

import java.util.ArrayList;
import java.util.List;

public class BackTracking {
    // Find all possible solutions and use the one you want 

    // 1.  Permutation problem --> arranging things in a order 
    /* Total permutations = n! 
       time complexities --> single step time * total solutions --> n * n! */

    public static void printPermutation(String str , String permutations , int idx) {
        if (str.length() == 0 ){ 
            System.out.println(permutations );
            return;
        }
        for(int i = 0 ; i < str.length() ; i ++){ 
            char current = str.charAt(i) ; 
            String newStr = str.substring(0,i) + str.substring(i+1); 
            printPermutation(newStr, permutations + current, idx+1);
        }
    }


    // Problem name -->  N Quenes only applicable for ( N > 3 )
    /*  1 ) N x N chessboard
        2 ) N Queens
        3 ) Print all solutions where queens are safe

        time complexity --> n*n
     */

        public static boolean isSafe(int row, int col, char[][] board) {

        // Horizontal 
        for (int j = 0; j < board.length; j++) { 
            if (board[row][j] == 'Q') { 
                return false;
            }
        }

        // Vertical 
        for (int i = 0; i < board.length; i++) { 
            if (board[i][col] == 'Q') { 
                return false;
            }
        }
            
        // Upper left 
        for (int r = row, c = col; c >= 0 && r >= 0; c--, r--) {
            if (board[r][c] == 'Q') { 
                return false;
            }
        }

        // Upper right  
        for (int r = row, c = col; c < board.length && r >= 0; c++, r--) {
            if (board[r][c] == 'Q') { 
                return false;
            }
        } 
        
        // Lower left  
        for (int r = row, c = col; c >= 0 && r < board.length; c--, r++) {
            if (board[r][c] == 'Q') { 
                return false;
            }
        }

        // Lower right  
        for (int r = row, c = col; c < board.length && r < board.length; c++, r++) {
            if (board[r][c] == 'Q') { 
                return false;
            }
        }

        return true; 
    }

    public static void saveBoard(char[][] board, List<List<String>> allBoards) {
        List<String> newBoard = new ArrayList<>();
        for (int i = 0; i < board.length; i++) { 
            StringBuilder row = new StringBuilder(); // StringBuilder is more efficient here
            for (int j = 0; j < board[0].length; j++) { 
                if (board[i][j] == 'Q') { 
                    row.append('Q');
                } else { 
                    row.append('.');
                }
            }
            newBoard.add(row.toString());
        }
        allBoards.add(newBoard);   
    }

    public static void helper(char[][] board, List<List<String>> allBoards, int col) {
        if (col == board.length) { 
            saveBoard(board, allBoards);
            return;
        }
        
        for (int row = 0; row < board.length; row++) { 
            if (isSafe(row, col, board)) { 
                board[row][col] = 'Q'; 
                
                // Move to the next column
                helper(board, allBoards, col + 1); 
                
                board[row][col] = '.';
            }
        }
    }

    public static List<List<String>> solveQueen(int n) {
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];
        
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                board[i][j] = '.';
            }
        }
        
        helper(board, allBoards, 0);
        return allBoards;
    }

    public static void main(String[] args) {
        // Print the result so you can visualize the solutions
        List<List<String>> solutions = solveQueen(4);
        
        System.out.println("Total solutions found: " + solutions.size() + "\n");
        for (List<String> board : solutions) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println("------");
            }
        }
     
}
