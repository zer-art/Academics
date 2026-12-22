import java.util.Scanner;

public class Class_9 {
    //patterns
    public static void main(String[] args) {
        // solid rectangle 
        /* 
        int i = 1 ;
        String pattern = "*" ;
        String repeated = pattern.repeat(5) ;
        while (i < 5 ){ 
            System.out.println(repeated);
            i++ ;
        } 
        */
        // hollow rectangle 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int input = sc.nextInt();
        
        /* 
        // Loop through each row
        for (int row = 1; row <= input; row++) {  
            // Loop through each column in that row
            for (int col = 1; col <= input; col++) {
                // If we are on any of the 4 edges, print a star
                if (row == 1 || row == input || col == 1 || col == input) {
                    System.out.print("*");
                } else {
                    // Otherwise, print a space for the hollow center
                    System.out.print(" ");
                }
            }
            
            // Move to the next line after completing a row
            System.out.println();
        }
            */
           /* 
        for(int i = input ; i > 0 ; i = i - 1){
            String pattern = "*" ;
            String repeated = pattern.repeat(i) ;
            System.out.println(repeated);
        }

        for(int i = input ; i > 0 ; i = i - 1){
            for(int j = i ; j > 0 ; j = j - 1){
                 System.out.print("$");
            }
            System.out.println();
        }
            */

        /* 

        for (int i = 0 ; i <= input ; i++){
            for(int j = input - i ; j >= 0; j=j-1){ 
                System.out.print(" ");
            }
            for(int k = i ; k >= 0; k=k-1){ 
                System.out.print("$");
            }
            System.out.println();
        } 
            */

        /* 
        for(int i = 1 ; i <= input ; i++){ 
            for (int j = 1; j <= i ; j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }
            */

        /* 
        for (int i = input ; i >= 1 ; i = i -1 ){ 
            for (int j = 1; j <= i ; j++){
                    System.out.print(j);
            }
            System.out.println();
        }
            */
           /* important pattern 
           
        int number = 1 ;
        for(int i = 1 ; i <= input ; i++){ 
            for(int j = 1 ; j <= i; j++ ){
                System.out.print(number);
                number++ ;
            }
            System.out.println();
        }
            */

        for (int i  = 1 ; i<= input ; i++ ){
            for (int j = 1 ; j<= i ;j++ ){ 
                if ((i+j)%2 == 0 ){
                    System.out.print("1");      
                }else { 
                    System.out.print("0"); 
                }
            }
            System.out.println();        }
    }

}
