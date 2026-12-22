import java.util.*;
public class Class_5 {
    // operators and input 
    public static void main(String[] args) {
        //input 
        Scanner sc = new Scanner(System.in);
        // single word 
        String name = sc.next();
        // to print complete line 
        String full_name = sc.nextLine();
        // similiarly nextint and nextdfloat works and all other primitive data types 
        int a = 10 ;
        int b = 5 ;
        System.out.println((a*b)/(a-b));
        System.out.println(name);
        System.out.println(full_name);

        int c = sc.nextInt();
        int d = sc.nextInt();

        int sum = c + d ;
        System.out.println("sum of "+(c)+" + "+(d)+" is "+(sum));

    }
}
 