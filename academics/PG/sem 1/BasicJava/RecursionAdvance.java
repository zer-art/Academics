import java.util.ArrayList;

public class RecursionAdvance {
    // Print all permutations of a string 
    public static void strPermutations(String str, String permutations) {
    // Base Case: If the original string is empty, we've formed a complete permutation
        if (str.length() == 0) { 
            System.out.println(permutations);
            return;
        }
    
    // Loop through the remaining characters in the string
        for (int i = 0; i < str.length(); i++) { 
            char currChar = str.charAt(i);
        
        // Remove the chosen character from the string
        // e.g., if str = "abc" and i = 1 (currChar = 'b'), newStr = "a" + "c" = "ac"
            String newStr = str.substring(0, i) + str.substring(i + 1); 
        
        // Recurse with the remaining string and the updated permutation
            strPermutations(newStr, permutations + currChar);
        }
    }

    // count total path in a maze to move from (0,0) to (n,n) 
    public static int countPaths (int i , int j , int n , int m  ){
        if ( i ==n || j ==m){
            return 0 ;
        }
        if (i==n-1 && j == m-1){
            return 1;
        }
        // move downwards 
        int downPaths = countPaths(i+1, j, n, m);
        // move right 
        int rightPaths = countPaths(i, j+1, n, m);

        return downPaths + rightPaths ;
    }

    // place 1Xm tiles in a floor of n X m 
     public static int placeTiles(int n , int m ) {
        if ( n == m ){ // if n = m then only two ways are possible either all vertical or all horizontal 
            return 2 ;
        }
        if ( n < m ){ // if n<m then only one way possible that all should in the orientation of n 
            return 1 ;
        }

        //vertical --> then next floor have 
        int verticalPlacements = placeTiles(n-m, m);
        // horizontal --> then next floor have 
        int horizontalPlacements = placeTiles(n -1 , m);

        return verticalPlacements + horizontalPlacements ;
     }

    // Find the number of ways in which you can invite n people to your party, single or in pairs
    public static int pairsGuests(int n ) {
        if (n<=1){ 
            return 1 ;
        }
        // single --> if  first called single 
        int singleCalled = pairsGuests(n-1); 
        // pairs --> if first called in pairs 
        int pairsCalled = (n-1)* pairsGuests(n-2);
        return singleCalled+pairsCalled ;
        
    }


    //Print all the subsets of a set of first n natural numbers
    // time complexity --> O(2^n)
    /*
    Instead of calculating a single total, this creates a Decision Tree that splits at every step.
    Start at n = 3:
    Include 3: subset becomes [3]. Calls n = 2.
    Include 2: subset becomes [3, 2]. Calls n = 1.
    Include 1: subset becomes [3, 2, 1]. Calls n = 0.
    Base Case hit (n==0): Prints 3 2 1 and returns.
    Backtrack: Removes 1. subset goes back to [3, 2].
    Exclude 1: Calls n = 0 with [3, 2].
    Base Case hit (n==0): Prints 3 2 and returns. 
    Backtrack: Removes 2. subset goes back to [3].
    Exclude 2: subset is [3]. Calls n = 1...
    This pattern repeats until every possible branch of the tree is explored.
    */

    public static void printSubset(ArrayList<Integer> subset){
        for(int i= 0;i < subset.size();  i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.println();
        
    }

    public static void subsetsOfNaturalNum (int n , ArrayList<Integer> subset ){
        if (n==0){ 
            printSubset(subset);
            return ;
        }
        // STEP 1: The Choice to INCLUDE
        subset.add(n); 
        subsetsOfNaturalNum(n-1, subset); // Plunges down the "yes" branch

        // STEP 2: The Backtrack (Undoing the choice)
        subset.remove(subset.size()-1); // Removes the element we just added

        // STEP 3: The Choice to EXCLUDE
        subsetsOfNaturalNum(n-1, subset); // Plunges down the "no" branch   
    }

    public static void main(String[] args) {
        // strPermutations("abc", "");
        int n = 4 , m = 3 ;
        // int totalPaths = countPaths(0, 0, n, m) ;
        // System.out.println(totalPaths);
        //int totalPlacements = placeTiles(n, m) ;
        //System.out.println(totalPlacements);
        System.out.println(pairsGuests(n)) ;
        ArrayList<Integer> subset = new ArrayList<>(); 
        subsetsOfNaturalNum(n, subset);
    }
}
 