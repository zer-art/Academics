import java.util.HashMap ; 
import java.util.Map;
import java.util.Set;

/* 
stores two things (basically dictonary of python )
unordered and unique value pair 
*/

public class Hashmap{ 
    public static void main(String[] args) {
        // key , value data type 
        HashMap<String, Integer> map = new HashMap<>() ;

        //Intertion 
        map.put("india" , 120 );
        map.put("china" , 100);
        map.put("japan" , 20 );
        map.put("pak" , 70 );
        map.put("US" , 97 );

        // print map 
        System.out.print(map);

        //update -> if the key exists else create a new pair 
        map.put("india" , 130 ); 

        // print map 
        System.out.println();
        System.out.print(map);

        // search -> return true if present else false 
        map.containsKey("china"); 

        // geting value of key -> if exists gives the value if doesnt gives null
        System.out.println();
        System.out.println(map.get("US"));

        /*Method of writing for loops for collection(objects)
            // this will directly traverse the values of an array without touching its index 
            for(int val : arr){ 
                
            }
        */

        // advised method 
        // using similiar loop for hashmaps 
        // iterate through all enteries in map (using entry set)
        System.out.println();
        for ( Map.Entry<String ,Integer > e : map.entrySet()){ 
            System.err.print(e.getKey() +" " +  e.getValue() + " -> ");
        }

        // unadvised method 
        // iterate through only keys (using key set)
        System.out.println();
        Set<String> keys = map.keySet ();
        for (String key : keys) {
            System.out.print(key + " " + map.get(key) + " -> " );
        }

        // remove 
        map.remove("pak");
    }
}