import java.util.HashSet ;
import java.util.Iterator ;
public class Hashset{ 
    /* 
    Insert / Add        O(1)
    search / contains   O(1) 
    delete / remove     O(1) 
    */
    
    public static void main(String[] args) {
        
        HashSet<Integer> set = new HashSet<>() ; 
        // set only contains uniqe elements 
        set.add(1) ; 
        set.add(2) ;
        set.add(3) ;
        set.add(4) ;
        set.add(6) ;
        
        // To check if theres a element in the set 
        if (set.contains(1)){ 
            System.out.println("set contains ");       
        }
        if (!set.contains(9)){ 
            System.out.println("set does not contains ");       
        }
        // delete the element
        set.remove(4) ; 
        if (!set.contains(9)){ 
            System.out.println("set does not contains ");       
        }
        //size 
        System.out.println(set.size());   
        //print all element of the set 
        System.out.println(set); 


        //Iterator -> requied to iterate through unordered data structures 
        Iterator<Integer> it = set.iterator() ;

        /* 
        this is just for visualisation as set is unordered there no gurantee the below will be true : 
        
            null -> 1 -> 2 -> 3 
            # pointing can be random 
     
        hasNext -> return true if the current element have any next else false 
        return false on the end as there is no next 
        Next -> returns the next value it pointing 
        */
        while (it.hasNext()){ 
            System.out.print(it.next() + "->");
        }
    }   
}