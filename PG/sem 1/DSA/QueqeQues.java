package DSA;

// Apply Queqe using 2 stacks 
/* 
1 . This can neveb be done eficiently 
2 . Either the push operation be o(n) oe pop and push will be of o(n)

operation   |  IN Ideal Queue  |     Solution 1     |     Solution 2    |
add         |       O(1)       |        O(n)        |        O(1)       |
remove      |       O(1)       |        O(1)        |        O(n)       |
peek        |       O(1)       |        O(1)        |        O(n)       |


*/

public class QueqeQues {

    static class Stack{
        Node head ; 

        static class Node{
            Node next ;
            int data ;

            public Node(int data){ 
                this.data = data ;
                this.next = null ;
            }
        }
        // is empty 
        public  Boolean isEmpty(){ 
            return head == null ;
        }

        // add --> push 

        public void push(int data){ 
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode ;
                return ; 
            }
            newNode.next = head ; 
            head = newNode ; 
        }

        // remove --> pop

        public  int pop(){ 
            if(isEmpty()){ 
                System.out.println("nothing to pop");
                return -1 ; 
            }
            Node top = head ;
            head = head.next ; 

            return top.data ; 
        }
        public void peek(){ 
            if(isEmpty()){ 
                System.out.println("Nothing to peek");
                return ; 
            }
            System.out.println(head.data);
            return ;
        }

    }

    public class Queue{ 
        Stack Q = new Stack();
        Stack O = new Stack(); 

        public void AddToQue(int data){ 
            while (!Q.isEmpty()){ 
                int elem = Q.pop() ;
                O.push(elem);
            }
            Q.push(data);

            while (!O.isEmpty()){ 
                int elem = O.pop() ;
                Q.push(elem);
            } 
        }
    }    
}
