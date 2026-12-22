public class Class_16 {
    // bit manipulation 
    // in binary position is calculated from right to left 
    /* 
    Get --> knowing any bit 
    Set --> Set a bit to 1 
    Clear --> make the bit 0 
    Update -->  if 0 then converts to 1 and if one then converts to 0 
*/
    // changing the postions of the bit is known as bit mask
    public class BitManipulationDemo {
    public static void main(String[] args) {
        int n = 5; // Binary: 0000 0101
        int pos = 1; // We want to look at or change the bit at index 1 (the second bit from the right)

        // 1. Get Bit (Check if the bit at 'pos' is 1 or 0)
        int bitMask = 1 << pos; // 0000 0010
        if ((n & bitMask) == 0) {
            System.out.println("Bit at position " + pos + " was 0");
        } else {
            System.out.println("Bit at position " + pos + " was 1");
        }

        // 2. Set Bit (Force the bit at 'pos' to be 1)
        int newNumberSet = n | bitMask; 
        System.out.println("After setting bit: " + newNumberSet); // 5 | 2 = 7 (0000 0111)

        // 3. Clear Bit (Force the bit at 'pos' to be 0)
        int clearMask = ~bitMask; // 1111 1101
        int newNumberClear = n & clearMask;
        System.out.println("After clearing bit: " + newNumberClear); // 5 & 253 = 5 (it was already 0)
        
        // 4. Quick Odd/Even check
        int num = 42;
        System.out.println(num + " is " + (((num & 1) == 0) ? "Even" : "Odd"));
    }
}
}
