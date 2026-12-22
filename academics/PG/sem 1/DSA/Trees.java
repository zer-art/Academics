public class Trees { 
    static int idx = -1; 
    
    // 1. Made the Node class static
    static class Node { 
        int data; 
        Node left; 
        Node right; 

        Node(int val) { 
            this.data = val; 
            this.left = null; 
            this.right = null; 
        }
    }

    static Node treeBuilder(int[] node) {
        idx++;
        if (node[idx] == -1) {
            return null;
        }
        Node newNode = new Node(node[idx]); 
        newNode.left = treeBuilder(node);
        newNode.right = treeBuilder(node);

        return newNode;
    }
    
    public static void main(String args[]) { 
        // 2. Added -1 terminators to build a valid tree structure
        // This array builds a tree where 2 is root, 3 is left child, 4 is right child, etc.
        int[] nodes = {2, 3, -1, -1, 4, -1, 5, -1, -1}; 
        Node root = treeBuilder(nodes); 
    }
}