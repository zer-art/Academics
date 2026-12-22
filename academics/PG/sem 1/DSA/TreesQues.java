package DSA;

import java.util.LinkedList;
import java.util.Queue;

public class TreesQues {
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

    public static class binaryTree {

        static int idx = -1;

        /*
         * Builds a binary tree from preorder data, where -1 represents null.
         * Each call returns the root of the subtree it has built.
         */
        public Node treeBuilder(int node[]) {
            idx++;
            if (node[idx] == -1) {
                return null;
            }
            Node newNode = new Node(node[idx]);
            newNode.left = treeBuilder(node);
            newNode.right = treeBuilder(node);

            // in the end we get the root
            return newNode;
        }

        // asked in the snapeal
        /*
         * Diameter of tree -> Number of Nodes in the Longest path between any 2 nodes
         * 
         * There are two cases for this question
         * 1. Diameter passing through the node
         * 2. Diameter not passign through the node
         * 
         * also have 2 approaches :
         * Approach 1 : O(n^2)
         * case 1 : Diameter Left Subtree
         * case 2 : Diameter Right Subtree
         * case 3 : Add Left Subtree height , Right Subtree height , +1 (for the root
         * Node )
         */
        /*
         * Returns the height of a tree by taking the larger child height and
         * adding one for the current node.
         */
        public static int heightOfTree(Node root) {
            if (root == null) {
                return 0;
            }
            int heightL = heightOfTree(root.left);
            int heightR = heightOfTree(root.right);

            return 1 + ((heightL >= heightR) ? heightL : heightR);

        }

        /*
         * Calculates the diameter by checking the left subtree, right subtree,
         * and the path that passes through the current node.
         */
        public int diameterOfTree(Node root) {
            if (root == null) {
                return 0;
            }
            int leftD = diameterOfTree(root.left);
            int rightD = diameterOfTree(root.right);
            int diameter = 1 + heightOfTree(root.left) + heightOfTree(root.right);

            return Math.max(diameter, Math.max(leftD, rightD));
        }

        /*
         * Approach 2 : O(n )
         * method is to canculate height and diameter for a node simultaneously
         * case 1 : Diameter Left Subtree
         * case 2 : Diameter Right Subtree
         * case 3 : Add Left Subtree height , Right Subtree height , +1 (for the root
         * Node )
         */

        // define a custom structure to get the return type in this form
        static class TreeInfo {
            int height;
            int diam;

            public TreeInfo(int height, int diam) {
                this.height = height;
                this.diam = diam;
            }
        }

        /*
         * Returns height and diameter together so each subtree is traversed once.
         */
        public TreeInfo _diameterOfTree(Node rootNode) {
            if (rootNode == null) {
                return new TreeInfo(0, 0);
            }

            TreeInfo left = _diameterOfTree(rootNode.left);
            TreeInfo right = _diameterOfTree(rootNode.right);

            int NodeHeight = Math.max(left.height, right.height) + 1;

            int leftD = left.diam;
            int rightD = right.diam;

            int diameter = left.height + right.height + 1;

            int NodeDiameter = Math.max(Math.max(leftD, diameter), rightD);

            TreeInfo Info = new TreeInfo(NodeHeight, NodeDiameter);

            return Info;
        }

        /*
         * Match Subtree of another Tree
         * 1. Match the rootNode or the both trees first
         * 2. Do transversal if not find via left then right
         * 3. If found check both left then right and so on till null
         */

        /*
         * Checks whether two trees have the same values and the same structure.
         * Both null nodes match; only one null node means the trees differ.
         */
        public boolean isIdenticalTree(Node rootNode, Node subRootNode) {
            if (rootNode == null && subRootNode == null) {
                return true;
            }
            if (rootNode == null || subRootNode == null) {
                return false;
            }
            if (rootNode.data == subRootNode.data) {
                return isIdenticalTree(rootNode.left, subRootNode.left)
                        && isIdenticalTree(rootNode.right, subRootNode.right);
            }
            return false;
        }

        /*
         * Searches every node as a possible subtree root, then compares matching
         * candidates using isIdenticalTree.
         */
        public boolean findSubTree(Node rootNode, Node subRootNode) {
            if (subRootNode == null)
                return true;
            if (rootNode == null)
                return false;

            if (isIdenticalTree(rootNode, subRootNode)) {
                return true;
            }

            return findSubTree(rootNode.left, subRootNode) || findSubTree(rootNode.right, subRootNode);
        }

        /*
         * Sum of Nodes at k th level
         */

        /*
         * Uses breadth-first traversal to add the values found at the requested
         * level. The root is level zero in this method.
         */
        public int sumAtKth(Node rootNode, int level) {
            int currLevel = 0;
            int sum = 0;
            if (rootNode == null) {
                return 0;
            }

            Queue<Node> levelNodes = new LinkedList<>();

            levelNodes.add(rootNode);
            levelNodes.add(null);

            while (!levelNodes.isEmpty()) {
                Node currNode = levelNodes.remove();
                if (currNode == null) {
                    ++currLevel;
                    if (currLevel > level || levelNodes.isEmpty()) {
                        break;
                    } else {
                        levelNodes.add(null);
                    }
                } else {
                    if (currLevel == level) {
                        sum += currNode.data;
                    }
                    if (currLevel < level) {
                        if (currNode.left != null) {
                            levelNodes.add(currNode.left);
                        }
                        if (currNode.right != null) {
                            levelNodes.add(currNode.right);
                        }
                    }
                }
            }
            return sum;
        }

    }

    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        binaryTree binaryT = new binaryTree();
        Node rootNode = binaryT.treeBuilder(nodes);
        System.out.println(rootNode.data);
        System.out.print("Diameter of binary tree " + binaryT.diameterOfTree(rootNode) + "\n");
        System.out.print("Diameter of binary tree using O(n) " + (binaryT._diameterOfTree(rootNode)).diam + "\n");
        int nodes1[] = { 3, -1, 5, -1, -1 };
        binaryTree.idx = -1;
        binaryTree subTree = new binaryTree();
        Node subTreeRootNode = subTree.treeBuilder(nodes1);
        System.out.print("Same Subtree exits in the tree : " + (binaryT.findSubTree(rootNode, subTreeRootNode)) + "\n");
        System.out.print("Sum of nodes of tree at the level : " + (binaryT.sumAtKth(subTreeRootNode, 0)) + "\n");

    }
}
