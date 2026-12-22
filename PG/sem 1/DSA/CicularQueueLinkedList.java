public class CicularQueueLinkedList {
    static Node tail; 

    static class Node{ 
        int data ;
        Node next ;

        public Node(int data){ 
            this.data = data; 
            this.next = null ; 
        }
    }

    // Is empty 
    public static Boolean isEmpty(){ 
        return tail == null ; 
    }

    // add 
    public static void add(int data){ 
        Node node = new Node(data) ;
        if(isEmpty()){ 
            tail = node ; 
            tail.next = tail ;
            return ; 
        }
        node.next = tail.next;
        tail.next = node ; 
        tail = node ; 
    }

    // remove 

    public static int remove(){ 
        if(isEmpty()){ 
            System.out.println("nothing to remove");
            return 0 ; 
        }
        Node head = tail.next ;

        if(head == tail){ 
            tail = null; 
        }else{
            tail.next = head.next ; 
        }        
        return head.data ; 
    }

    // peek 

    public static int peek(){
        if (isEmpty()) {
            System.out.println("nothing to peek");
            return 0 ; 
        }
        return tail.next.data ;
    }   

}
