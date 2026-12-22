// also known as prefix , digital search , retrival tree 

public class TRIE{
    Node root = null ; 
    // mostly used for search 
    // use string prefix like "apple" and "app" both have prefix "a","ap","app"
    // it stores the prefix once only 
    // It can have k numbers of childrens known as (k-ary)
    // time coplexity for search is O(l) where l is length 
    // root is an empty 
    // prefix is not empty 

    static class Node{ 
        // each Node have a array of its children Node of 26 size 
        // and by the index on which the next Node is stored we determine the next alphabet 
        Node[] childeren ; //array of  26 from 'a' to 'z'
        boolean EndOfWord ;
 
        Node(){ 
           childeren =  new Node[26] ; 
           for (int i = 0 ; i < childeren.length ;i++){ 
               childeren[i] = null ; 
           }
           EndOfWord = false ;
        } 
    }

    public Node createNode(){ 
        return new Node() ; 
    }
    public Node insert(String[] words){ 
        if(root == null){ 
            root = createNode() ; 
        }
        for (int i = 0 ; i < words.length ; i++){ 
            Node temp = root ;
            for (int j = 0 ; j < words[i].length(); j++){ 
                 int idx = words[i].charAt(j) - 'a';
                 // 2. If the node for this letter doesn't exist, create it
                 if (temp.childeren[idx] == null){          
                    temp.childeren[idx] = createNode();
                }
                // 3. Move temp to the next node regardless of whether we just created it or it already existed
                temp = temp.childeren[idx];   
            }
            // 4. Mark the end of the word ONLY after finishing the inner loop
            temp.EndOfWord = true;
        }
        return root ; 
    }


    // search function 
    public boolean search (String word ){ 
        Node temp = root ; 
        for(int i = 0 ; i < word.length() ; i++){ 
            int idx = word.charAt(i) -'a' ;
            if (temp.childeren[idx] == null){ 
                 return false ; 
            }else { 
                temp = temp.childeren[idx];
            }
        }
        return temp.EndOfWord;
    }

    //Given an input string and a dictionary of words, find out if the input string can be broken into a space-separated sequence of dictionary words.
    // wordsl 1 = (i, like, sam, samsung, mobile, ice)
    // key = "ilikesamsung"
    // output: true 
    
    public boolean wordBreak(String[]  words , String key){ 
        root = insert(words) ; 
        
        return wordBreakHelper(key) ; 
    }

    boolean wordBreakHelper(String key){
        // Base case: If the string is empty, we successfully matched all parts
        if (key.length() == 0 ){ 
            return true ; 
        }
        for (int i = 1 ; i <= key.length() ; i++ ){ 
            // If the first part is a valid word in the Trie, 
            // recursively check if the second part can also be broken down
            String firstPart = key.substring(0,i);
            String secondPart = key.substring(i);
            if (search(firstPart) && wordBreakHelper(secondPart)) { 
                return true ; 
            }
        }
        return false ;  
    }
    
    public static void main(String[] arg){ 
        
        String words[] = {"the", "a", "there", "their", "any"};
        String key = "thereanya";
        TRIE trie  = new TRIE() ; 
        System.out.println(trie.wordBreak(words, key)) ;
        
    } 
}