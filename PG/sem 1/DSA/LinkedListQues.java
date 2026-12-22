package DSA;

import javax.swing.plaf.TreeUI;

class LLQues {
    Node head;
    int size = 0; 

    class Node {
        String data;
        Node next;

        public Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(String data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            return;
        }
        node.next = head;
        head = node;
        size += 1 ; 
    }

    public void printList() {
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void addLast(String data){ 
        Node node = new Node(data) ; 
        if (head == null){ 
            head = node ; 
            return ; 
        }
        Node currNode  = head ; 
        while ( currNode.next != null ){ 
            currNode = currNode.next ;
        }
        currNode.next = node ; 
        node.next = null ; 
    }

    // remove nth element in the end 

    public void removeNth(int n){ 
        if (head == null || n <= 0 || n > size) {
        return; 
        }

        // 2. Edge case: Removing the head node
        if (n == size) {
            head = head.next;
            size--;
            return;
            }
        Node currNode = head ; 
        int idx = size - n ; 
        for ( int i = 1 ; i <= idx ; i++ ){ 
            currNode = currNode.next ; 
        } 
        currNode.next = currNode.next.next  ; 
        return ; 
    }

    public void deleteNth(int n){
        if (head == null){ 
            System.out.println("Linked List empty "); 
            return ; 
        } 
        Node currNodePtr = head ; 
        int size = 0 ; 
        while (currNodePtr != null){ 
            size ++  ; 
            currNodePtr = currNodePtr.next ; 
        }

        if (n < 1 || n > size) {
        System.out.println("Invalid position");
        return;
        }

        currNodePtr = head ; 

        if (n == 1){ 
            head = head.next ;
            return ; 
        }

        for (int i = 1 ; i < n -1 ; i++  ){ 
                currNodePtr = currNodePtr.next ;
            }
            currNodePtr.next = currNodePtr.next.next ;      
        return ; 
    }

    // reverse a linked list    

    public void reverseLL(){ 
        if ( head == null || head.next == null) { 
            System.out.println("List is empty or contains a single element only ") ; 
        return ;
        }
        
        Node currNodePtr = head.next ;
        Node prevNode = head; 

        while ( currNodePtr.next != null) {
            Node nextNode = currNodePtr.next ; 
            currNodePtr.next = prevNode ; 
            prevNode = currNodePtr ;
            currNodePtr = nextNode ; 
        }

        head.next = null ; 
        head = prevNode ;
    } 

    public Node reverseLLRec(Node head){ 
        if(head == null || head.next == null){ 
            return head ; 
        }

        Node newHead = reverseLLRec(head.next);
        head.next.next = head ; 
        head.next = null ; 

        return newHead ;
    }

    public boolean validPalindrome(Node head) { 
    // Edge case: an empty list or single-node list is a palindrome
    if (head == null || head.next == null) {
        return true;
    }

    // Phase 1 --> Get to the middle using fast and slow pointers 
    Node slowPtr = head;
    Node fastPtr = head;
    
    // Fix: Check both fastPtr AND fastPtr.next to avoid NullPointerExceptions
    while (fastPtr != null && fastPtr.next != null) {
        slowPtr = slowPtr.next;  
        fastPtr = fastPtr.next.next;
    }

    // Phase 2 --> Reverse the second half of the linked list 
    Node prevNode = null; // Fix: Start with a clean null to avoid cycles
    Node curr = slowPtr;  // Start reversing from the middle
    
    // Fix: Continue until the current node is null to ensure the last node is reversed
    while (curr != null) {
        Node nextNode = curr.next; // Temporarily store the next node
        curr.next = prevNode;      // Flip the arrow backwards
        prevNode = curr;           // Move prevNode forward
        curr = nextNode;           // Move curr forward
    }
    
    // Phase 3 --> Check if it's a palindrome
    Node left = head;
    Node right = prevNode; // Fix: prevNode is now the head of the reversed half
    
    // Fix: We only need to loop until the right half hits null
    while (right != null) {
        if (left.data != right.data) { 
            return false; // Mismatch found
        }
        left = left.next;
        right = right.next;
    }
    
    return true; 
    }
}

public class LinkedListQues {
    public static void main(String[] args) {
        LLQues list = new LLQues();
        list.addFirst("1");
        list.addFirst("2");
        list.addFirst("3");

        list.removeNth(1);

        list.printList();
    }

}
