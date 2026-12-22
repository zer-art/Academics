package DSA;
/* ArrayList and Linked list are better for the stack implemetation 
    where as array have a issue of limitied size so we need to check a extra condition if the array is completely is filled or not   */

public class StackLinkedList {
    static class Node{ 
        int data ; // defining the class variable
        Node next ; 

        public Node(int data){ 
            this.data = data ;
            this.next = null ; // this will also work as next = null cause there is no name conflict 
        }
    }
    static class Stack{ 
        public static Node head ;

        public static boolean stackEmpty(){ 
            return head == null ; 
        }
        
        public static void push(int data){ 
            Node node = new Node(data); 
            if (stackEmpty()) { 
                head = node ;
                return ;
            }  
            node.next = head ; 
            head = node;  
            return ;           
        }

        public static int  pop() { 
            if (stackEmpty()) {
                System.out.println("there is no element to pop");
                return -1;
            }
            int top = head.data ;
            head = head.next; 
            return top;
        }

        public static int peek(){ 
            if (stackEmpty()) {
                System.out.println("there is no element to pop");
                return -1;
            }
            return head.data ;
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack() ; 
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        while (!s.stackEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
        System.out.println(s.peek());

    }
}
