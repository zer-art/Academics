import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SubArrSum { 
    record res(int ans, List<ArrayList<Integer>> ar) {}
    
    static res subArraySum(int[] arr , int k){ 
        // Map stores: (prefix_sum -> List of indices where this sum occurred)
        HashMap<Integer, List<Integer>> map = new HashMap<>(); 
        
        // Base case: prefix sum of 0 occurs at conceptual index -1
        List<Integer> initialList = new ArrayList<>();
        initialList.add(-1);
        map.put(0, initialList); 

        int sum = 0; 
        List<ArrayList<Integer>> ar = new ArrayList<>();

        for (int j = 0; j < arr.length; j++){ 
            sum += arr[j];
            
            // If we found a valid prefix sum, reconstruct the subarray
            if (map.containsKey(sum - k)) {
                List<Integer> startIndices = map.get(sum - k);
                
                for (int start : startIndices) {
                    ArrayList<Integer> sub = new ArrayList<>();
                    // Extract elements from (start + 1) to current index j
                    for (int i = start + 1; i <= j; i++) {
                        sub.add(arr[i]);
                    }
                    ar.add(sub); // Add the actual subarray to our results
                }
            }
            
            // Record the current index for this prefix sum
            if (!map.containsKey(sum)) {
                map.put(sum, new ArrayList<>());
            }
            map.get(sum).add(j);
        }

        // Return the size of the list as the answer, along with the list itself
        return new res(ar.size(), ar);
    } 
    
    public static void main(String[] args) {
        int arr[] = {10, 2, -2, -20, 10};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        
        res result = subArraySum(arr, sc.nextInt());
        
        System.out.println("Number of subarrays: " + result.ans());
        System.out.println("The subarrays are: " + result.ar());
        
        sc.close();
    }
}