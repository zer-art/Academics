public class RecursionBasic {
    // recusrsion basic 
    /* In recursion the calls happens in stack 
     recursion does not take the same variable multiple times like loops 
     hence it raises the problems like stack overflow as it is memory heavy  
     */
    // Print numbers 
    public static void printNum(int n) { // --> for this code the stack would have the length n + 2  . 
        if (n == 0){ // --> base case 
            return ;
        }else {
            printNum(n-1); // --> recursion 
            System.out.println(n);
        }
       
    }

    // Print sum of n natural numbers 
    // Method 1 
     public static int printSum(int n) { // --> for this code the stack would have the length n + 2  . 
        if (n == 0 ){ // --> base case 
            return 0 ;
        }
       return n + printSum(n-1); // --> recursion 
        
     }

     // Method 2
    public static void printSum(int i, int n, int sum) {
    if (i == n) {
        sum += i; 
        System.out.println(sum);
        return;  
    }
    
    sum += i;
    printSum(i + 1, n, sum); 
    } 
    // Print the fibonacci sequence till nth term
    // fibonacci sequence --> 0 , 1 , 1 (0+1 ) , 2 (1+1) ,3 , 5 .....
    // a,b,c --> a + b = c and so on 
    public static void fibonacci(int i, int n, int a, int b) {
    if (i == n) {
        return;
    }
    System.out.print(a + ", ");
    
    fibonacci(i + 1, n, b, a + b);        
    }

    //Print x^n (stack height = n)
    public static int calcPow ( int x , int n ) { // --> Stack height is approximetly n 
        if(n==0){ // --> 0th power of any number is 1 
            return 1 ;
        }
        if (x==0){ // --> any power of 0 will result in 0 
            return 0 ;
        }
        int xPownm1 = calcPow(x, n-1);
        int xPown = x * xPownm1; // --> x * X^(n-1) and this will reperat till it reach x^1 
        return xPown ;
    }

    //Print x^n (stack height = logn)
    public static int logcalcPow ( int x , int n ) { // --> Stack height is approximetly n 
        if(n==0){ // --> 0th power of any number is 1 
            return 1 ;
        }
        if (x==0){ // --> any power of 0 will result in 0 
            return 0 ;
        }
        if (n % 2 == 0 ){ 
            return logcalcPow(x, n/2) * logcalcPow(x, n/2);
        }else { 
            return logcalcPow(x, n/2) * logcalcPow(x, n/2)  * x ;
        }
    }

    public static void main(String[] args) {
        int n = 5 ;
        printNum(n);
        System.out.println(printSum(n));
        fibonacci( 0 , 5 , 0 , 1);
        System.out.println(calcPow(2, n));
        // for example x = 2 n = 5 
        /* first run --> 2 * 2^(5-1) --> 2 * 2 * 2^(4-1) --> 2 * 2 * 2 * 2 ^ (3 -1 )
        goes till we get : 2 * 2 * 2 * 2 * 2 
         */
        System.out.println(logcalcPow(2, n));
    }
    
}
