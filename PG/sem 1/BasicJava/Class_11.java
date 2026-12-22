import java.util.Scanner;

public class Class_11 {
    // Functions
    public static void main(String[] args) {
        // void represents  that the function return type is nothing 
        /* 
        Public static is the concept of OOPs and requied to be returned 
        */
        Scanner sc  = new Scanner(System.in);
        String name = sc.nextLine() ;
        int value1 = sc.nextInt() ;
        int value2  = sc.nextInt() ;
        /* 
        calling out the funtion printMyName  */
        printMyName(name);
        addTwoNum(value1,value2); 
        System.out.println(factorial(value1));
        sc.close(); 

    }
    // functions are stored in stack in memeory each one known as stack frame 
    public static void printMyName (String name){
        System.out.print(name);
        return ;
    }
    public static void addTwoNum(int value1,int value2) {
        System.out.println(value1+value2);
        return;
    }
    public static int factorial(int num) {
        if (num == 0 || num == 1) {
        return 1;
    }
        int fact = num * factorial(num - 1);
        return fact ;
    }
}
