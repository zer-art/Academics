package DSA;

/* Works on FIFO principle
Method Name | operation in  Queqe
Add         |   Enque
Remove      |   Denqueue
Peek        |   Front

Deque --> Double ended queqe
Front --> the head element 
Rear  --> the tail element 


using Linklist for Queue is considered good


operation   |  IN Ideal Queue  | Queue linked list  |
add         |       O(1)       |        O(1)        |
remove      |       O(1)       |        O(1)        |
peek        |       O(1)       |        O(1)        |   

*/

public class QueqeLinkedList {
    Node head ; 
    Node tail = head ; 
    int size ; 

    class Node{ 
        // Class properties
        int data ; 
        Node next ; 
        
        // class methods 
        public Node(int data){ // constructor 
            this.data = data ;
            this.next = null ; 
            }   
    }

    public Boolean isEmpty(){ 
       return head == null & tail == null ; 
    }

    // Add fucntion  

    public void add(int data){ 
        Node node = new Node(data); 
        if (isEmpty()){ 
            head = node ; 
            tail = head ;
            return ; 
        }
        tail.next = node ; 
        tail = tail.next ; 
    }

    // remove 
    public int remove(){ 
        if(isEmpty()){ 
            System.out.println("No Node to remove") ;
            return  0 ; 
        }
        Node node = head ; 
        head = head.next ;

        if (head == null) {
            tail = null;
        }
        return node.data ; 
    }

    // peek 

    public int peek(){
        if(isEmpty()){ 
            System.out.println("Nothing to peek");
            return 0 ; 
        }
        return head.data ;
    }

    public static void main(String[] args) {
        QueqeLinkedList q = new QueqeLinkedList();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(5);
        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}


    
