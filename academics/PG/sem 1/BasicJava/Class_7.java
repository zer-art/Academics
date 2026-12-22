import java.util.*;


public class Class_7 {
    //switch - cleaner version of if else 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int button  = sc.nextInt() ;
        switch (button) {
            case 1 : System.out.println("hello");
                break;
            case 2 : System.out.println("namaste");
                break;
            case 3 : System.out.println("ram ram");
                break;
            default: System.out.println("invalid input");
                break;
        }
    }   
}
