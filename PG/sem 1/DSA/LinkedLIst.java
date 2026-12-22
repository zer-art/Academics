package DSA;

/* 
Here we are creatin our custom linkedlist 
 */

class LL{ // we cant take linkedlist as name as it already exists in collection framework 
    Node head ; 

    //Tracking linkedlist size while creating it by adding or deleting the element 
    private int size ;
    LL (){
        this.size = 0 ; 
    } 

    class Node { // this it the subclass that contains the property of each node 
        String data; // Node will contain data 
        Node next ; // Node will conatain another variable next which is also the type of node 

        Node(String data){ // in constructor function we will pass the data 
            this.data = data ; // that data will become the property of the class object 
            this.next = null ; // And when we create a node we will by default set it next node to null  
            size++;
        }
    }

    // add operation --> there are two methods for it (add first , add last)

    // * Add first --> In a given linked list we want to add something at the first postion 
    /* 
    1 . first we create our node need to be added 
    2 . Then check if the head is null means there is no linkedlist existing 
    3 . Then we just declare our current defined node as the head node and return 
    4 . but if the linkedlist already exists then point the current declared to the head of the likned list 
    5 . Makes this node as the new head 
     */

    public void addFirst(String data){ 
        Node newNode = new Node(data);
        if (head == null){ // check if head is null that meant no linkedlist exists 
            head = newNode ; 
            return ;
        }
        newNode.next = head ; // point current declared node to the head of the linked list 
        head = newNode ; // and makes this node the new head 
    }

    // Add last 
    /* 
    1 . first we create our node need to be added 
    2 . Then check if the head is null means there is no linkedlist existing 
    3 . Then we just declare our current defined node as the head node and return 
    4 . write a while loop to traverse through the linkedlist by defining currentNode as a variable 
    5 . once we get the last node points its next to the node we created 

     */

    public void addLast(String data){ 
        Node newNode = new Node(data); // check if head is null that meant no linkedlist exists
        if (head == null){ 
            head = newNode ; 
            return ; 
        }
        // ** imp --> never update the head for traverse we will loose the the starting nodes till the current node 

        Node currentNode = head; // set currentNode variable at start 
        while ( currentNode.next != null){  // travererse towards backward till we get null as the next 
            currentNode = currentNode.next ; // basically gettting the last node of the linkedlist 
        }
         
        currentNode.next = newNode ; // now assign the last node next to new node that we defined above 
    }

    // print linked list 

    public void printLinkedList(){ 
        if (head == null){ 
            System.out.println("LinkedList is empty ");
            return;
        }

        Node currentNode = head; // set currentNode variable at start 
        while ( currentNode != null){  // travererse towards backward till we get null as the next 
            System.out.print(currentNode.data + " --> "); // print data of each node 
            currentNode = currentNode.next ; // basically gettting the last node of the linkedlist 
        }        
        System.out.println("null");
       
    }

    // Delete operation --> there are two methods for it (delete first , delete last)

    // * delete first --> Delete the element from the first position 

    /* 
    1. check if the node is empty then print list is already empty 
    2. If list is not empty then assign the next head to the current head 
     */

    public void deleteFirst(){ 
        if(head == null){ 
            System.out.println("linkedlist is already empty");
            return ; 
        }
        // ** garbage collector of java will deal with the the node that previouly was the head **
        size--;
        head = head.next ; 
    }

    // add last 
    /* 
    1. check if the node is empty then print list is already empty 
    2. Traverse till the second last element and point its next to null 
     */


    // method 1 : 

    public void deletelast(){ 
        // Case 1: The list is empty
        if(head == null){ 
            System.out.println("linkedlist is already empty");
            return ; 
        }

        size--;
        
        // Case 2: The list has exactly one node
        if (head.next == null) {
            head = null; // Removing the only node makes the list empty
            return;
        }

        // Case 3: The list has two or more nodes
        Node currentNode = head ; 
        while(currentNode.next.next != null){ // we never iterate using head 
            currentNode = currentNode.next ; 
        }

        currentNode.next = null ;
    }

    //method 2 
    public void deleteLastElem(){ 
        // Case 1: The list is empty
        if(head == null){ 
            System.out.println("linkedlist is already empty");
            return ; 
        }

        size--;

        // Case 2: The list has exactly one node
        if(head.next == null){ 
            head =null ;
            return ;
        }

        // Case 3: The list has two or more nodes
        Node secondLastNode = head ;
        Node lastNode = head.next ;

        while (lastNode.next != null){ 
            lastNode = lastNode.next ;
            secondLastNode = secondLastNode.next ; 
        }
        secondLastNode.next = null ; 
    }

    public int getSize(){ 
        return size ;
    }

    // reversing a linklist with complexity O(1) using Three pointer iterative method 

    public void reverseIterativeLL(){ 
        if (head == null || head.next == null){ 
            System.out.println("list is empty or have a single node ");
            return ; 
        }
        /* implementing three pointer logic  --> for reversing linked list 
            1. In this logic we first create three consecutive pointers 
            2. Store all three so none of them get lost in garbage collector 
            3. then rotate the current (middle node) next towards the previous 
        */

        Node prevNode = head ; // 1 . previous node 
        Node curNode = head.next ; // 2 . current node 
        

        while (curNode != null) {
            Node nextNode = curNode.next ; // 3 . next node 
            curNode.next = prevNode ;

            // update --> by shifting the nodes by 1 towards tail 
            prevNode = curNode ; 
            curNode = nextNode; 

        }
        // Fix the connection at the end that remains 
        head.next = null ; 
        head = prevNode ;
    }

    public Node reverseRecursiveLL(Node head){ 
        // if there no element or 1 element 
        if (head == null || head.next == null){ 
            return head ; 
        }

        // if more than one elemenet 
        Node newHead = reverseRecursiveLL(head.next); // we already passed 3 here 

        /* assume head = 4 head.next = 3 , head.next.next = 2 
        4-->3-->2
        then it will become 
        */
        head.next.next = head ; // 3-->4
        head.next = null ; // 4-->null
        
        return newHead ; // we get the 3-->4-->null in our first recurssion 
    }

    // remove n the node from the end of the linked list 

    public void remNthNodeEnd(int n ){ 
        if (head == null){ 
            System.out.println("empty linked list");
            return ; 
        }
        Node curNode = head ;
        int node = 1  ; 
        while (node < (size - n +1)) {
            curNode = curNode.next ; 
            node++ ; 
        }  
        curNode.next = curNode.next.next ;
        
    }
    
}
public class LinkedLIst {
    public static void main(String[] args) {
        LL list = new LL(); // creating a class object list  of LL class 
        /*  
        list.addFirst("a");
        list.addFirst("b");
        list.printLinkedList(); 
        list.addLast("c");
        list.printLinkedList(); 
        list.deleteFirst();
        list.printLinkedList(); 
        list.deletelast();
        list.printLinkedList();
        list.addLast("d");
        list.printLinkedList();
        System.out.println(list.getSize() );
        */
       list.addFirst("1");
       list.addFirst("2");
       list.addFirst("3");
       list.addFirst("4");
       list.printLinkedList();

       list.reverseIterativeLL();
       list.printLinkedList();

       list.head = list.reverseRecursiveLL(list.head) ; 
       list.printLinkedList();

    }
}
 