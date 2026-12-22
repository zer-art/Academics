import java.util.Scanner;

public class Class_13 {
    // 2D array 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter columns : ");
        int columns = sc.nextInt();
        
        int [][] array2D = new int [rows][columns];

        for( int r = 0 ; r < rows ; r++ ){
            for( int c = 0 ; c < columns; c++ ){
                System.out.println("enter val " + (r)+(c));
                int val = sc.nextInt();
                array2D[r][c] = val ; 
            }
        }
        for( int r = 0 ; r < rows ; r++ ){
            for( int c = 0 ; c < columns; c++ ){
                System.out.print(array2D[r][c] + " ");
            }
            System.out.println();
        }
        System.out.print("enter element to find out : ");
        int elem = sc.nextInt();
        for( int r = 0 ; r < rows ; r++ ){
            for( int c = 0 ; c < columns; c++ ){
                if (array2D[r][c] == elem){ 
                    System.out.print("index of "+(elem)+" is "+(r)+ " , "+(c));
                }    
            }
        }
        System.out.print("element "+ (elem) + " does not exists in the array ");
        
    }
}
 