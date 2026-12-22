import java.util.*;

public class Class_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int age = sc.nextInt();

        if (age >= 18 ) {
            System.out.println("adult");        
        }else {
            System.out.println("Not adult");
        }

        if (age % 2 == 0 ) {
            System.out.println("even");        
        }else {
            System.out.println("odd");
        }


        int value1 = sc.nextInt() ;
        int value2  = sc.nextInt() ;

        if (value1==value2){
            System.out.println((value1) + " is equal to " + (value2));
        }else {
            if (value1> value2) {
                System.out.println((value1) + " is greater than " + (value2));                
            }
            else { 
                System.out.println((value2) + " is greater than " + (value1));
            }
        }
        
    }
}
