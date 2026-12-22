package DSA;
import java.util.*;

public class LinkedListCollectionFramework {
    public static void main(String[] args) {
        // method to define a collection data structure  
        LinkedList<String> list = new LinkedList<String>();
        // add operation 
        list.addFirst("a");
        list.addFirst("b");
        list.addLast("c");
        list.addLast("d");
        System.out.println(list);
        System.out.println("size of the list : "+list.size());

        // iterate through elements 
        for(int i = 0 ; i < list.size() ; i++ ){ 
            System.out.print(list.get(i) + " --> ");
        }
        System.out.println("null");

        // searching the element 
        String val = "a" ;
        for(int i = 0 ; i < list.size() ; i++ ){ 
            if (list.get(i) == val){ 
                System.out.print(list.get(i));
            } 
        }

        // deleting / removing elements 
        list.removeFirst(); 
        System.out.println(list);
        list.removeLast() ;
        System.out.println(list);
        list.remove(1); 
        System.out.println(list);
    }
    
}
 