public class BST {
    /*
     * Binary Search Tree
     * Time complexity for search is O(H) where h is the height
     * In average cases height is log(N)
     * hence in the average cases the complexity come out to be log(n) so it is used
     * for fast lookup
     * It inherits Binary tree with these more properties
     * -> Left subtree Nodes < Root
     * -> Right subtree Nodes > Root
     * -> left and right subtree are also BST with no duplicats
     * 
     * but in some cases we are asked to think BST with suplicates existing
     * 
     * when we traverse BST in Inorder we always get sorted sequence (LS ,root , RS
     * )
     */

    /*
     * Binary search Tree search (Binary seach )
     * 1. It uses similiar algo checks the value at root if the value is small look
     * in left sub tree and if big then towards right subtree
     * 2. In worst case complexity will be O(h) h-> is the height
     * 3. In average case it come out to be log(N) cause its not neccessary that the
     * node we want is always be in the end ;
     */

    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    /*
     * Inserts data into the correct position and returns the root of this subtree.
     * The recursive call returns the changed child subtree, so we assign it back
     * to root.left or root.right. The final return keeps this subtree connected
     * to its parent. For example, inserting into root.left must still return the
     * current root to the caller.
     */
    public static Node insert(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (root.data > data) {
            // left subtree
            root.left = insert(root.left, data);
        } else {
            // right subtree
            root.right = insert(root.right, data);
        }
        return root;
    }

    /*
     * Visits the left subtree, the current node, and then the right subtree.
     * In a BST, this order prints values in sorted order.
     */
    public static void inorder(Node rootNode) {
        if (rootNode == null) {
            return;
        }
        inorder(rootNode.left);
        System.out.print(rootNode.data + " ");
        inorder(rootNode.right);

    }

    /*
     * Searches for data by moving left when data is smaller and right when it is
     * larger. The worst-case time complexity is O(H), where H is the tree height.
     */
    public static boolean isThere(int data, Node root) {
        if (root == null) {
            return false;
        }
        if (root.data > data) {
            return isThere(data, root.left);
        } else if (root.data == data) {
            return true;
        } else {
            return isThere(data, root.right);
        }
    }

    /*
     * Deletes a value from the BST and returns the root of the updated subtree.
     * Returning the root lets the parent reconnect its left or right child after
     * deletion, especially when the deleted node is replaced by a child.
     */

    public static Node delNode(Node root, int data) {
        if (root.data > data) {
            root.left = delNode(root.left, data);
        } else if (root.data < data) {
            root.right = delNode(root.right, data);
        } else {
            // case 1 -> No child
            // delete Node
            // return null to parent
            if (root.left == null && root.right == null) {
                return null;
            }
            // case 2 -> one child
            // Delete node
            // replace with child node

            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // case 3 -> two child
            // replace value with the inorder successor
            // delete the node for the inorder succesor
            // inorder succesor always fall in either the case 1 or the case 2
            // Method to find inorder Successor :
            // left most in right subtree

            Node IS = inorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delNode(root.right, IS.data);
        }
        return root;
    }

    /*
     * Finds the smallest node in a subtree by repeatedly moving left.
     * This node is the inorder successor when starting at a right subtree.
     */
    public static Node inorderSuccessor(Node rootNode) {
        if (rootNode == null || rootNode.left == null) {
            return rootNode;
        }
        return inorderSuccessor(rootNode.left);
    }

    public static void main(String[] args) {
        int data[] = { 5, 1, 3, 4, 2, 7 };
        Node rootNode = null;
        for (int i = 0; i < data.length; i++) {
            rootNode = insert(rootNode, data[i]);
        }
        int a = 2;
        inorder(rootNode);
        System.err.println("");
        System.err.print(isThere(a, rootNode));
    }
}
