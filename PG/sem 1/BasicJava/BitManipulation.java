import java.util.Scanner;

public class BitManipulation {
    public static void main(String[] args) {
        //Get --> to know the bit value 
        /* 1 . create a bit mask (by left shifting the base value( 0001 = 1) by i position which we want to check in the original )
           2 . perform operation between the bit mask and the original (AND) 
           3 . After and if we get the sum as non 0 then the bit was 1 and if 0 then the bit was 0 */
        // eg : Get the 3d bit (position 2 ) of a number n = 0101
        int n = 5 ; // decimal value of binary number n = 0101
        int pos = 2 ; // position we want to check the bit in this case 2 pos of 0101 is 1
        int bitMask = 1<<pos ; // standard way of creating the bitMask 1<<position
        
        if ((bitMask & n ) == 0){ // checking the AND operation between original n = 0101 and bitMask = 0100
            System.out.println("bit was 0 ");
        }else { 
            System.out.println("bit was 1 ");
        }
        // Set --> set any bit to 1 
        /* 1 . same steps as Get in just step insted of AND , OR is used as the opertation 
         */
        // eg : Set the 2nd bit (position 1 ) of a number n = 0101
        n = 5 ; // 0101
        pos = 1 ;// indexing start from 0 
        bitMask = 1<<pos ; // 0001 --> 0010
        int newNum = n | bitMask ; // 0101 OR 0010 --> 0111 (7 in decimal)
        System.out.println(newNum);

        // Clear Bit --> set any bit to 0 
        /* 1 . First two steps are same (operation is AND WITH NOT )
           2 . Find NOT of the bit mask 
           3 . Then perform AND with the original 
         */
        // eg : Clear the 3rd bit (position = 2) of a number n. (n= 0101)
        n = 5 ; // 0101
        pos = 2 ;// indexing start from 0 
        bitMask = 1<<pos ; // 0001 --> 0100
        int notBitMask = ~(bitMask) ; // 0100 --> 1011
        int newNum1 = notBitMask & n ; // 1011 AND 0101 --> 0001
        System.out.println(newNum);
        
        //update bit --> updating any bit to either 1 or 0 irespective of what the bit previously is 
        /* There are two cases : 
         a) we need to convert the bit into 0 : 
            1 . perform operation AND with NOT 
         b) we need to convert the bit into 1 : 
            1 . perform operation OR 

        initial steps for both is same as others 
         */
        // eg : Update the 2nd bit (position = 1) of a number n to 1. (n = 0101)
        
        Scanner sc = new Scanner(System.in) ;
        n = 5 ; // 0101
        pos = 1 ;// indexing start from 0 
        int opr = sc.nextInt() ; // if operation is 1 then update bit to 1 else to 0 
        bitMask = 1<<pos ; // 0001 --> 0010  
        if (opr == 1){ // if needed to be updated into 1 
            int newNum2 = bitMask | n ; // 0010 OR 0101 --> 0111
            System.out.println(newNum2);
        }else { // if needed to be updated into 0
            int newNum2 = ~(bitMask) & n ; // 0010 --> 1101 AND 0101 --> 0101
            System.out.println(newNum2);
        } 
        sc.close();    
       
    }
}
 