import java.util.ArrayList;
import java.util.Collections ;

/* 
// ArrayList --> 
    * Create a new node and join it to previous nodes  
    * We only store objects(classes) in ArrayList (Integer , Float , String , Boolean )
    * Arraylists are stored in a heap memory
*/

public class ARRAYLIST {
    // Array --> continuous storage of data , having fixed sizes once declared , only primitive data types and obejects can be stored 

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(); // ArrayList of intergers 
        // ArrayList<String> strList = new ArrayList<>();
        // ArrayList<Boolean> boolList = new ArrayList<>();

        // Add element function in the end 
        list.add(2);
        list.add(3);
        System.out.println(list);
        // output --> [2, 3]

        // Get element at a index function
        System.out.println(list.get(0));
        int atIdx1 = list.get(1);
        System.out.println(atIdx1);
        // output --> 2
        // output --> 3

        // To add element between 
        list.add(1,1);
        System.out.println(list);
        // output --> [2, 1, 3]

        // Set element or modify the element 
        list.set(0,5);
        System.out.println(list);
        // output --> [5 , 1, 3]

        // Delete/remove  element 
        list.remove(2);
        System.out.println(list);
        // output --> [5, 1]

        // Size/Length of arraylist 
        int size = list.size();
        System.out.println(size);
        // output --> 2 ([5, 1])

        // loops on arraylist 
        for( int i = 0 ; i < list.size() ; i++){ 
            System.out.println(list.get(i));
        }
        System.out.println();

        // Sorting --> all non primitive data structures that comes under collections will have this sort function 

        Collections.sort(list); // sort in ascrending order 
        System.out.println(list);
    }
    
}
