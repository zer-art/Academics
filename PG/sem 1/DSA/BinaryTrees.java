/* 
tree -> Hirerchical data structure  
         [10]           level 1     depth 1 
        /    \
      [5]    [15]       level 2     depth 2
     /  \    /  \
   [2]  [7] [12] [20]   level 3     depth 3
   
Binary trees -> Maximum 2 branches from a single node 
    1. parent node -> have astleat 1 child node
    2. child node -> 
    3. sibling node -> child node of same parent 
    4. Ancestor node -> all the praents nodes till root node 
    5. level -> can also be started from 0 as well as 1 
    6. depth ->
    7. subtree -> 
            a. left subtree
            b. left subtree

tree traversal -> 
DFS 
    1. Preorder -> Time complexity O(n)
                a. root
                b. left subtree
                c. right subtree
    2. Inorder -> Time complexity O(n)
                a. left subtree
                b. root
                c. right subtree
    3. PostOrder -> Time complexity O(n) 
                a. left subtree
                b. right subtree
                c. root
BFS 
    4. Level Order -> Time complexity O(n)  
                a. ITs hard 

*/

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTrees {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {

        static int idx = -1;

        /*
         * Builds a tree from preorder data. The value -1 means there is no node
         * at that position. Each recursive call returns a subtree root, which is
         * assigned to the new node's left or right child.
         */
        public Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            // in end we get root
            return newNode;
        }

        /*
         * Prints root, then the left subtree, then the right subtree.
         * Reaching null means there is nothing to visit.
         */
        public void preorder(Node root) {
            if (root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
            return;
        }

        /*
         * Prints the left subtree, root, and right subtree in that order.
         */
        public void inorder(Node root) {
            if (root == null) {
                return;
            }
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }

        /*
         * Prints the left subtree, right subtree, and root in that order.
         */
        public void postorder(Node root) {
            if (root == null) {
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        /*
         * Visits nodes level by level using a queue. A null marker identifies
         * the end of one level so a new line can be printed.
         */
        public void levelOrder(Node node) {
            if (node == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>(); // declaring a queue storing Nodes using liked list
            q.add(node);
            q.add(null);

            while (!q.isEmpty()) {
                Node currNode = q.remove();
                if (currNode == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }

        }

        /*
         * Counts the current node plus the nodes in both child subtrees.
         * The empty tree contributes zero nodes.
         */
        public int countNodes(Node rootNode) {
            if (rootNode == null) {
                return 0;
            }
            return 1 + countNodes(rootNode.left) + countNodes(rootNode.right);
        }

        /*
         * Adds the current node's value to the sums of both child subtrees.
         * The empty tree contributes zero to the sum.
         */
        public int sumOfNodes(Node rootNode) {
            if (rootNode == null) {
                return 0;
            }
            return rootNode.data + sumOfNodes(rootNode.left) + sumOfNodes(rootNode.right);
        }

        /*
         * Finds the larger child-subtree height and adds one for the current node.
         * An empty tree has height zero.
         */
        public int heightOfTree(Node rootNode) {
            if (rootNode == null) {
                return 0;
            }
            int heightOfleft = heightOfTree(rootNode.left);
            int heightOfright = heightOfTree(rootNode.right);

            return 1 + ((heightOfleft >= heightOfright) ? heightOfleft : heightOfright);
        }
    }

    /*
     * build tree pre order -> 1 , 2, 4 , -1 , -1 , 5 ,-1 , -1 , 3 , -1 , 6 , -1 ,
     * -1
     */
    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree binaryTree = new BinaryTree();
        Node rootNode = binaryTree.buildTree(nodes);

        System.out.println("Root node is " + rootNode.data);

        binaryTree.levelOrder(rootNode);
        System.out.print("count of nodes in the binary tree is " + binaryTree.countNodes(rootNode));
        System.out.println();
        System.out.println("sum of nodes in the binary tree is " + binaryTree.sumOfNodes(rootNode));
        System.out.print("sum of nodes in the binary tree is " + binaryTree.heightOfTree(rootNode));
    }

}