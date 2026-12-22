package DSA;
import java.util.*;

public class StackCollectionQues {
    // puch a element to the bottom of the stack
    public static void pushAtBottom(int data , Stack<Integer> s) {
        if(s.isEmpty()){ // base case 
            s.push(data);  
            return ;
        }
        int top = s.pop();
        pushAtBottom(data, s); // use recursion for this 
        s.push(top);
    }

    // reverse a stack 
    public static void reverseStack(Stack<Integer> s) {
        if(s.isEmpty()){ // base case 
            return ;
        }
        int top = s.pop();
        reverseStack(s); 
        pushAtBottom(top, s);   
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        pushAtBottom(4 , s);
        while(!s.isEmpty()){ 
            System.out.println(s.peek()); 
            s.pop();
    }
    }

    
    
}
