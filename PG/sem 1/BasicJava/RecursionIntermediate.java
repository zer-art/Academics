import java.util.HashSet;
import java.util.Scanner;
import java.util.concurrent.StructureViolationException;

public class RecursionIntermediate {
    // Tower of Hanoi --> thansfering the rings from one tower to another having three towers in total ( src , helper , destination )
    /* There are two rules to do that : 
    1 ) only one ring can be shifted at a time 
    2 ) only smaller ring can be placed on a bigger ring  */
    // complexity : O(2^n) 
    public static void townOfHanoi(int n , String src , String helper , String dest ){ 
        if(n ==1 ){ 
            System.out.println("transefer Disk " + n + " from " + src + " to " + dest );
            return ;
        }
        townOfHanoi(n-1, src, dest , helper);
        System.out.print("transefer Disk " + n + " from " + src + " to " + dest );
        townOfHanoi(n-1, helper, src  , helper);
    }

    // Reverse out the string 
    // method 1 
    public static void reverseStr(String str ){
        // 1. The Base Case: If the string is empty or null, stop.
        if (str == null || str.length() == 0) {
        return;
        }
        // 2. The Recursive Step: Call the method again, passing the string 
        // WITHOUT its first character.
        reverseStr(str.substring(1));
        // 3. The Action: Print the first character of the CURRENT string.
        // Because of how the recursive stack works, this line won't actually 
        // execute until the base case is reached, printing the word backwards!
        System.out.print(str.charAt(0));
        
    }
    
    // Reverse out the string 
    // method 2
    public static void revStr(String str , int idx ){
        if ( idx == 0 ){  
            System.out.print(str.charAt(idx));
            return ;
        }
        System.out.print(str.charAt(idx));
        revStr(str, idx-1);
    }

    // overloding --> writing a seperate function just to set default parameters 
    public static void revStrOver(String str) {
        revStr(str, str.length()-1);
    }

    // Find the Fist and Last occurance of the element in a string 
    // method 1 
    static int first = -1;
    static int last = -1;

    public static void getOccurrence(String str, char charToGet, int idx) {
        // 1. THE BASE CASE (Always goes first!)
        // If our index has reached the length of the string, we are done.
        if (idx == str.length()) {
            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
            return;
        }

        // 2. THE CHECK
        if (str.charAt(idx) == charToGet) {
            // If 'first' is still -1, this is the very first time we found it
            if (first == -1) {
                first = idx;
            }
            // We always update 'last'. By the time the recursion finishes, 
            // this will hold the very last index we found.
            last = idx;
        }

        // 3. THE RECURSIVE STEP
        // Call the method again, moving the index forward by 1
        getOccurrence(str, charToGet, idx + 1);
    }

    // Find the Fist and Last occurance of the element in a string 
    // method 2 
    public static int f = -1 ; // by definig public and static they can be used in all fuctions and remain static all over the fuction 
    public static int l = -1 ; 
    public static void findOccurance(String str , int idx , char elem) {
        if (idx == str.length()){ 
            System.out.println("first " + f + "last " + l) ;
            return ;
        }
        char curr = str.charAt(idx) ; 
        if (curr == elem ){ 
            if (f == -1 ){ 
                f = idx ;
            }else{ 
                l = idx;
            }
        }
        findOccurance(str, idx+1, elem);
    }

    // check if a array is strictly increasing (sorted)
    public static boolean checkSorted (int arr[] , int idx ){
        if (idx == arr.length-1){ 
            return true ; 
        }
        if (arr[idx] >= arr[idx+1]){ 
            return false ;
            } 
        return checkSorted(arr, idx+1) ;
    }
    // move all x to the end of the string 
    public static String req = "";
    public static void xInEnd (String str , int idx , int count  ) {
        if (idx <= str.length() - 1){
            if(str.charAt(idx) == 'x'){ 
            xInEnd( str , idx + 1 , count + 1) ;
            }else{ 
            req = req + str.charAt(idx) ;
            xInEnd( str , idx + 1 , count) ;
            }
        }else {
            if(count == 0 ){ 
                return ;  } 
            else { 
                req = req + "x";
                xInEnd(str, idx, count - 1);
            }
        }
    }

    // Remove all duplicated from the String 
    public static boolean map[] = new boolean[26] ; // create a array having 26 columns(for all 26 letters ) all filled with false 
    public static void remDup(String str , int idx , String newStr) {
        char currChar = str.charAt(idx) ;
        if(idx == str.length()-1){  // if we already hover through all elements of string then print the new string and return 
            System.out.println(newStr);
            return ;
        }
        if (map[currChar - 'a']){ // we are checking if the any element in the index a to z  is already true 
            remDup(str, idx+1, newStr);
        }else{ // if it is already false then set it true and add the char to new string  
            newStr += currChar; 
            map[currChar-'a'] = true ;
            remDup(str, idx+1, newStr); 
        }
    }

    // gettig all sub sequences of a string like "abc" --> abc , ab , ac , bc , a , b, c , ___ (empty one )
    public static void subSeq (String str , int idx , String newStr) { // time complesity is 2^n 
        // we are basically gives the element to either occur or not in the string 
        if (idx == str.length()){ 
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        // to be in the new str 
        subSeq(str, idx+1, newStr+currChar); // add the elem in the string 
        // no to be in the new str 
        subSeq(str, idx+1, newStr); // do not add the elem in the string 
    }

    // gettig all unique sub sequences of a string like "aaa" --> aaa , aa ,a ,____
    // for this we use the same code just use a different data structure to store the subsequences a hashset same as set in python 
    public static void uniSubSeq (String str , int idx , String newStr , HashSet<String> set) { 
        if (idx == str.length()){ 
            if (set.contains(newStr)){ // do nothing if it wasnt 
                return ;
            }else { 
                System.out.println(newStr); // print if the element is not in the set earlier 
                set.add(newStr); //Save it so we don't print duplicates later
                return ;
            }  
        }
        char currChar = str.charAt(idx);
        // to be in the new str 
        uniSubSeq(str, idx+1, newStr+currChar , set); // add the elem in the string 
        // no to be in the new str 
        uniSubSeq(str, idx+1, newStr , set ); // do not add the elem in the string 
    }


    // print key pad combinations --> need to watch the video to understand it again
    public static String keypad[] = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static void printCombinations(String str , int idx , String combination) {
        if(idx == str.length()){
            System. out. println(combination);
            return;}
        char currChar = str.charAt(idx);
        String mapping = keypad[currChar-'0'] ; // it will gives us the keypad number and the string associated with it for eg  2 --> "def"
        for (int i = 0 ; i < mapping.length() ; i++ ){// takes out each elem one by one like 'd' then 'e' then 'f' 
            printCombinations(str, idx+1, combination + mapping.charAt(i)); // now all the above will happen for the next level 
            /* so takes the next keypad num
               get it kepad string 
               and run the loop to get each single element 
               and make the combination as the loop d will takes all the next keypad num elemnts and so on 
             */
        }
    } 
     
    public static void main(String[] args) {
        int n = 3 ;
        townOfHanoi(n, "s", "h", "d");
        reverseStr("ABCD");
        revStrOver("ABCD");
        String myWord = "programming";
        // Start searching at index 0 for the letter 'r'
        getOccurrence(myWord, 'r', 0); 
        findOccurance(myWord, 0,'r' ); 
        int arr[] = {1,42,5} ;
        System.out.println(checkSorted(arr, 0));
        xInEnd("xxaxpplxex", 0, 0);
        System.out.println(req);
        String newWord = "" ;
        remDup(myWord, 0, newWord );
        System.out.println(newWord);
        subSeq("abc", 0, "");
        HashSet<String> set = new HashSet<>();
        uniSubSeq("aaa", 0, "", set );
        printCombinations("23", 0, "");
    }
}

