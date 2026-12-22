public class Class_3 {
    // Data Types 
    /*primitive and non primitive 

    # primitive : 

    primitive have fixed sizes of data type 

    numbers have two categories 
    1.integers 
    2.floating 
    
    we can only store values within there range only 
    to make readable we can use _ between number in code 
    with in integer we have 4 types 
    1 .byte   1 byte -128 to 127
    2 .short  2 byte 
    3. int    4 byte 
    4. long   8 byte 
    smallest to largest size 

    floating point 
    1. float 6 to 7 precision need to add a suffix of F or f in end 
    2. double 15 to 16 precision 

    char : store a single character within ''
    contains all the characters like special character or other things like different language characters . 
    boolean : either false or true

    these 8 comes under primitive data types with there respective size 
    */
   public static void main(String[] args) {
    
    byte b = 100 ;
    short s = 200 ; 
    int i = 3252 ;
    long l = 12_535_53 ; 

    System.out.println(b);
    System.out.println(i);
    System.out.println(s);
    System.out.println(l);

    float f = 1.25f ; 
    double d = 12.46 ; 
    System.out.println(d);
    System.out.println(f);

    char c = 'd';
    boolean bool = true ;
    System.out.println(c);
    System.out.println(bool);

    int ab = 'a' ;
    System.out.println(ab) ; 
    /* do typecasting if possible like it automatically changes char value to asci value  */

    /* we can use 0b or 0B to represnt a binary number 
     */
    System.out.println(0b10110) ;
    /* we can use 0 to represnt a binary number 
     */
    System.out.println(0120) ;
    /* we can use 0x or 0X to represnt a binary number 
     */
    System.out.println(0x325) ;
   }
}
