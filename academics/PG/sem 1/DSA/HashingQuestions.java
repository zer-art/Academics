import java.util.ArrayList;
import java.util.HashMap ;
import java.util.HashSet;
import java.util.Map;
import java.util.Arrays;

public class HashingQuestions {
    // Majority Elements : 
    // Given an integer array of sizen, find all elements that appear more than i n/3 times.
    // numsl] = (1, 3, 2, 5, 1, 3, 1, 5, 1); -> 1 
    static ArrayList<Integer> major(int nums[]){
        HashMap<Integer, Integer> map = new HashMap<>() ;
        int size =  nums.length ;
        for(int i = 0 ; i <size ; i++){ 
            if(map.containsKey(nums[i])){ 
                 map.put(nums[i],map.get(nums[i])+1 ) ; 
            }else{ 
                map.put(nums[i] ,1) ; 
            }
        }
        ArrayList<Integer> res = new ArrayList<>() ; 
        for ( Map.Entry<Integer ,Integer > e : map.entrySet()){ 
            if(e.getValue() > size/3){ 
                res.addFirst(e.getKey());
            }
        }
        return res ; 
    }

    // Union of 2 Array 

    public static HashSet<Integer> union2Arr(int ar1[] , int ar2[]){ 
        HashSet<Integer> set = new HashSet<>() ; 
        for(int i = 0 ; i < ar1.length ;i++){ 
            set.add(ar1[i]) ;
            }
            for(int i = 0 ; i < ar2.length ;i++){ 
                set.add(ar2[i]) ;
                }
        return set ; 
    }

    public static HashSet<Integer> union2ArrEn(int ar1[], int ar2[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : ar1) {
            set.add(num);
        }
        for (int num : ar2) {
            set.add(num);
        }
        return set;
    }

    record inter(int count , HashSet<Integer> set) {} ; 

    public static inter intersection(int ar1[], int ar2[]) {
        // 1. Sort both arrays in-place (O(1) extra space)
        Arrays.sort(ar1);
        Arrays.sort(ar2);
        
        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        int i = 0;
        int j = 0;
        
        // 2. Use two pointers to find matches in a single pass
        while (i < ar1.length && j < ar2.length) {
            if (ar1[i] < ar2[j]) {
                i++; // ar1 is smaller, move i forward
            } else if (ar1[i] > ar2[j]) {
                j++; // ar2 is smaller, move j forward
            } else {
                // Found a match!
                if (set.add(ar1[i])) { // .add() returns false if it was already in the set
                    count++;
                }
                i++;
                j++;
            }
        }
        
        return new inter(count, set);
    }

    // find iternary of tickets 
    public static void journey(HashMap<String , String> map){ 
        if (map == null || map.isEmpty()) return;
        // any city that is not in keys(from) but not in values(to) is the starting city
        HashSet<String> from= new HashSet<>(map.keySet());
        from.removeAll(map.values());

        String start = from.iterator().next();
        System.out.print(start+" -> ");
        route(map, start);
        
    }

    public static void route(HashMap<String , String> map , String start){ 
        if(map.containsKey(start)){ 
            System.out.print( map.get(start) + " -> ");
            start = map.get(start);
            route(map, start);
            return ;
        }
        System.out.println("null");
    }

    public static void journeyOptimised(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) return; // Edge case safety
    
        // 1. Find the starting city efficiently
        HashSet<String> starts = new HashSet<>(map.keySet());
        starts.removeAll(map.values()); // Removes all destinations in one step
        String currentCity = starts.iterator().next();
    
        // 2. Print the path using a safe while loop instead of recursion
        while (map.containsKey(currentCity)) {
            System.out.print(currentCity + " -> ");
            currentCity = map.get(currentCity); // Move to the next city
        }
        
        // Print the final destination and the end of the line
        System.out.println(currentCity + " -> null");
    } 
    
    public static void main(String[] args) {
        int ar[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        int ar1[] = {7, 3, 9} ;
        int ar2[] = {6, 3, 9, 2, 9, 4} ;
        ArrayList<Integer> m = new ArrayList<>() ; 
        m = major(ar) ;
        for(int i = 0 ; i < m.size() ; i++){ 
        System.out.println("Majority elements: " + m);            
        }
        HashSet<Integer> set = new HashSet<>(); 
        set = union2Arr(ar1 , ar2) ;
        System.out.println(set);

        HashMap<String , String> cities = new HashMap<>() ;
        cities.put("Chennai", "Bengaluru");
        cities.put("Mumbai", "Delhi"); 
        cities.put("Goa", "Chennai");
        cities.put("Delhi", "Goa");

        
        journey(cities);
    }
    
}  