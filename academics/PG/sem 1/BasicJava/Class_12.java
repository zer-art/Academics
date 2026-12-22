public class Class_12 {
    // Arrays 
    public static void main(String[] args) {
        int [] marks = new int[3] ;
        // another method to define array 
        // int marks[] = new int[3]
        //int[] marks = {100, 85, 90};
        marks[0] = 100 ; 
        marks[1] = 85 ; 
        marks[2] = 90 ; 
        // this command will provide some hash code of storage location 
        System.out.print(marks); 
        // there is no simple method to prrint all or to select particular range of array
        // so we need to run loop to get the values 
        for ( int i = 0  ; i < marks.length ; i++ ) {
            System.out.println(marks[i]);
        }
    }
}
