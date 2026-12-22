import java.util.*; 
public class Class_8 {
    //loops 
    public static void main(String[] args) {
        /* 
        // i++ = i + 1 
        // for loop - first check condition then run 
        for (int i = 0 ;i < 10 ; i = i+1 ){ 
            System.out.println((i) + " helloooo");
        }

        //while loop - first check condition then run 
        int i = 0 ;
        while (i < 10 ){ 
            System.out.println(i);
            i++ ;
        }
        //do- while - first run then check condition 
        // used when we need want loop to run once atleast 
        do { 
            System.out.println(i);
            i++ ;
        }while ( i < 5 );  */

        Scanner sc = new Scanner(System.in) ;
        int i = 0 ;
        int sum = i ;
        String output = "1" ;
        int user = sc.nextInt() ;
        while (i <= user ){ 
            sum = sum + i ;
            if (i > 1 ){
                output = output + " + " + i ;
            }
            i++ ;
            
        } 
        System.out.println(output + " = " + (sum));
    }
}
