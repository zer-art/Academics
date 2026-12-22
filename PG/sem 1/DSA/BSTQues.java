import java.util.ArrayList;

public class BSTQues{ 
    public static class Node{ 
        int data ; 
        Node left ;
        Node right;

        Node(int data){ 
            this.data = data ;
            this.left = null ; 
            this.right = null ; 
        }
    }

    public static class BST{ 
        Node root = null ; 
        public Node treeBuilder(int nodes[]){ 
            for (int i = 0 ; i < nodes.length ; i++ ){ 
                root = insert(root ,nodes[i]) ;
            }
            return root ;
        }

        public Node insert(Node root , int data){
            if(root == null){ 
                root = new Node(data);
                return root ; 
            }
            else if (root.data > data ) { 
                root.left = insert(root.left , data ); 
            }
            else { 
                root.right = insert(root.right , data ) ;
            }
            return root ; 
        }

        public void inorder(Node root){ 
            if(root == null){ 
                return ;
            }
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right); 
        }

        public static boolean isThere(Node root , int data){ 
            if (root == null){ 
                return false ; 
            }
            if (root.data == data){ 
                return true ;
            }else if (root.data > data){ 
                return isThere(root.left , data) ;
            }else { 
                return isThere(root.right , data) ;
            }
        }

        public static Node delNode(Node root , int data){ 
            if (root.data > data){ 
                delNode(root.left , data) ;
            }else if (root.data < data){ 
                delNode(root.right , data); 
            }else { 
                if (root.left == null && root.right == null ){ 
                    root = null ; 
                }
                if (root.left == null){ 
                    return root.right ; 
                }else if (root.right == null ) { 
                    return root.left ; 
                }else { 
                    Node IS = inorderSuccesor(root.right) ; 
                    root.data = IS.data ;
                    root.right =  delNode(root.right, IS.data);  
                }
            }
            return root ; 
        }
        
        /*
         * Finds the smallest node in a subtree by repeatedly moving left.
         * This node is the inorder successor when starting at a right subtree.
         */
       public static Node inorderSuccesor(Node rootNode){ 
           if (rootNode == null || rootNode.left == null){ 
               return rootNode;
           }
           return inorderSuccesor(rootNode.left) ; 
       }

       public void printInRange(int minVal, int maxVal, Node root) {
           if (root == null) {
               return;
           }
           if (minVal <= root.data && root.data <= maxVal) {
               printInRange(minVal, maxVal, root.left); // Corrected the condition here
               System.out.print(root.data + " ");
               printInRange(minVal, maxVal, root.right);
           } else if (root.data < minVal) {
               printInRange(minVal, maxVal, root.right);
           } else {
               printInRange(minVal, maxVal, root.left);
           }
       }
       static ArrayList<Integer> paths = new ArrayList<>() ; 
       public void rootToLeaf(Node root ){ 
           if (root == null){           
            return ; 
           }
           
           paths.add(root.data); 

           if (root.left == null && root.right == null){ 
               for(int i = 0 ; i < paths.size(); i++){ 
                    System.out.print(paths.get(i) + " ");
               }
               System.err.println();     
           }else { 
               rootToLeaf(root.left);
               rootToLeaf(root.right); 
           } 
           paths.removeLast();
       }
       public static void printPath(ArrayList<Integer> path){ 
           for (int i = 0 ; i < path.size() ; i++){ 
               System.out.print(path.get(i) + "->");
           }
           System.err.println();
           return ; 
       }
       public void root2path(Node root , ArrayList<Integer> path ){ 
           if(root == null ){ 
               return ; 
           } 
           path.add(root.data) ; 
           
           if(root.left == null && root.right == null){ 
               printPath(path) ;
           }else{ 
               root2path(root.left, path);
               root2path(root.right, path);
           }
           path.removeLast(); 
       }
    }
    
    public static void main(String[] args) {
        int nodes[] = { 5, 1, 3, 4, 2, 7 };
        ArrayList<Integer> path= new ArrayList<>() ; 
        BST BinaryTree = new BST(); 
        Node root = BinaryTree.treeBuilder(nodes);
        BinaryTree.inorder(root);
        System.out.println();
        BinaryTree.printInRange(3, 6, root);
        System.out.println();
        System.out.println("Paths : ");
        BinaryTree.rootToLeaf(root);
        BinaryTree.root2path(root , path) ;
    }
}