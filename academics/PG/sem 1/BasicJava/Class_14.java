import java.lang.classfile.instruction.StoreInstruction;
import java.util.Scanner;

public class Class_14 {
    // String manipulation 
    public static void main(String[] args) {
/* 
        // String declaration 
        String name = "rony" ;
        System.out.print(name);
        // User Strings 
        Scanner sc = new Scanner(System.in) ;
        String wordOnly  = sc.next() ;// next --> only single word 
        System.out.print(wordOnly);
        String completeLine  = sc.nextLine(); //nextline --> complete line 
        System.out.print(completeLine);

        //length calculate 
        System.out.print(completeLine.length());

        // Char at 
        for(int i = 0 ; i <=completeLine.length() ; i++){ 
            System.out.println(completeLine.charAt(i)); // charAt --> provide the char at i 
        }
        String str1 = "apple" ;
        String str2 = "apple" ;

        // comparing strings point of difference of character in alphabeticall order
         Check three conditions 
        str1 > str2 : +ve value 
        str1 == str2 :  0 --> str1 == str2 do the same but fails in many cases thats why str1.compareTo(str2) == 0  is better way 
        str1 <  str2 : -ve value 

        Ex = hello <  wello 
        as h < w ( the first point of difference )
        
        if (str1.compareTo(str2) == 0 ){
            System.out.println("Strings are equal");
        }else {
            System.out.println("Strings are not equal");
        }
*/
        // substring 
        String sentence = "i am the greatest AI engineer" ;
        // Substring(begining index , ending index) --> begning index is inclusive but ending index is not inclusive
        String sub = sentence.substring(8,17) ;
        // if ending index is not given then it takes the last index and vice versa for the begining index 
        System.out.print(sub);
    }
    
}
