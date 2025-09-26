

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

class Node {
    long data;
    Node left, right;
    Node parent ;

    public Node(long data) {
        this.data = data;
        left = right = parent = null;
    }

}

class Bst {
    Node root;

    // Constructor
    Bst() {
        this.root = null;
    }

    Node add(long x) {
        if (root == null) {
            root = new Node(x);
            return root;
        }
        Node temp = root  ;
        Node parent = temp ;
        while (temp != null){
            parent = temp ;
            if (x > temp.data){
                temp = temp.right ;
            }
            else if (x < temp.data){
                temp = temp.left ;
            }
            else { // x is in the tree
                root =  splay(temp);
                return root;
            }
        }
        if (x > parent.data){
            parent.right = new Node(x) ;
            parent.right.parent = parent;
            root = splay(parent.right);
        }
        else {
            parent.left = new Node(x) ;
            parent.left.parent = parent;
            root = splay(parent.left) ;
        }
        return root ;

    }

    // Utility function to search a data in a BST
    Boolean find(long x) {
        if(root == null)
            return false;
        Node temp = root;
        while(temp.data != x) {
            if (x > temp.data) {
                if (temp.right == null)
                    return false;
                temp = temp.right;
            } else {
                if (temp.left == null)
                    return false;
                temp = temp.left;
            }
        }
        root = splay(temp);
        return true;
    }

    long sum(Node root , long l, long r){
        if(root == null)
            return 0;
        if(root.data > r)
            return sum(root.left, l, r);
        if(root.data < l)
            return sum(root.right, l, r);
        return root.data + sum(root.left, l, r) + sum(root.right, l, r);
    }

    Node findMin(Node root){
        if (root == null){
            return null ;
        }
        while (root.left!= null){
            root = root.left ;
        }
        return root ;
    }

    Node findMax(Node root){
        if (root == null){
            return null ;
        }
        while (root.right!= null){
            root = root.right ;
        }
        return root ;
    }

    Node delete(long x) { //Needs to be tested
//        if (root == null)
//            return null;
//        Node temp = root;
//        while (temp.data != x) {
//            if (x > temp.data) {
//                if (temp.right == null)
//                    return null;
//                temp = temp.right;
//            } else {
//                if (temp.left == null)
//                    return null;
//                temp = temp.left;
//            }
//        }
//        Node parent = temp.parent;
//        if (temp.right == null && temp.left == null) { // leaf node(no child)
//            if (parent != null) {
//                if (temp.parent.left != null && temp.parent.left.equals(temp)) temp.parent.left = null;
//                else temp.parent.right = null;
//            }
//            temp = temp.parent;
//
//        } else if (temp.right == null) { // One child
//            if (temp.parent != null) {
//                if (temp.parent.right != null && temp.parent.right.equals(temp)) {
//                    temp.parent.right = temp.left;
//                } else {
//                    temp.parent.left = temp.left;
//                }
//                temp.left.parent = temp.parent;
//            } else temp.left.parent = null;
//            temp = temp.left;
//        } else {
//            if (temp.left == null) {
//                if (temp.parent != null) {
//                    if (temp.parent.right != null && temp.parent.right.equals(temp)) {
//                        temp.parent.right = temp.right;
//                    } else {
//                        temp.parent.left = temp.right;
//                    }
//                    temp.right.parent = temp.parent;
//                }
//            }
//            //Two children
//            else {
//                if (temp.parent != null) {
//                    if (temp.parent.right != null && temp.parent.right.equals(temp)) {
//                        temp.parent.right = temp.right;
//                    } else {
//                        temp.parent.left = temp.right;
//                    }
//                }
//                Node minRightNode = findMin(temp.right);
//                if (minRightNode == null) {
//                    temp.right.left = temp.left;
//                    temp.left.parent = temp.right;
//                } else {
//                    minRightNode.left = temp.left;
//                    temp.left.parent = minRightNode;
//                }
//                temp.right.parent = temp.parent;
//            }
//            temp = temp.right;
//        }
//
//        if (parent != null) splay(parent);
//        else root = temp;
//        return temp;
        if (find(x)) {
            if (root.left == null) {
                root = root.right;
                if (root != null) {
                    root.parent = null;
                }
            } else {
                Node y = root.right;
                root = root.left;
                root.parent = null;
                Node maxNode = findMax(root);
                splay(maxNode);
                root.right = y;
                if (y != null) {
                    y.parent = root;
                }
            }
        }
        return null ;
    }

    static void inOrderTraversal(Node root){
        if (root == null) return;
        inOrderTraversal(root.left);
        System.out.println(root.data + " ");
        inOrderTraversal(root.right);
    }

    Node leftRotation(Node a){
        Node b = a.right;
        a.right = b.left;
        if (b.left != null) {
            b.left.parent = a;
        }
        b.parent = a.parent;
        if (a.parent == null) {
            root = b;
        } else if (a == a.parent.left) {
            a.parent.left = b;
        } else {
            a.parent.right = b;
        }
        b.left = a;
        a.parent = b;
        return b ;
    }

    Node rightRotation(Node a){
        Node b = a.left;
        a.left = b.right;
        if (b.right != null) {
            b.right.parent = a;
        }
        b.parent = a.parent;
        if (a.parent == null) {
            root = b;
        } else if (a == a.parent.right) {
            a.parent.right = b;
        } else {
            a.parent.left = b;
        }
        b.right = a;
        a.parent = b;
        return b ;
    }

    Node zig(Node node){
          if (node.parent.right == node){
             return leftRotation(node.parent);
          }
          else {
             return rightRotation(node.parent);
          }
    }

    Node zigZig(Node node, boolean right){
          if (right){
              leftRotation(node.parent.parent);
              return leftRotation(node.parent);
          }
          else {
              rightRotation(node.parent.parent);
              return rightRotation(node.parent);
          }
    }

    Node zigZag(Node node, boolean lR){
            if (lR){
                leftRotation(node.parent);
               return rightRotation(node.parent);
            }
            else {
                rightRotation(node.parent);
               return leftRotation(node.parent);
            }
    }

    Node splay(Node nodeX) {
        while (nodeX.parent != null) {
            Node father = nodeX.parent;
            Node grandFather = father.parent;
            if (grandFather == null) {
                zig(nodeX);
            } else if (nodeX == father.left && father == grandFather.left) {
                zigZig(nodeX, false);
            } else if (nodeX == father.right && father == grandFather.right) {
                zigZig(nodeX, true);
            } else if (nodeX == father.right && father == grandFather.left) {
                zigZag(nodeX, true);
            } else {
                zigZag(nodeX, false);
            }
        }
        root = nodeX;
        return nodeX;

    }

    public static void main(String[] args) {
        Bst bst = new Bst();
//        try {
//            System.setIn(new FileInputStream("C:\\Users\\USER\\Downloads\\project_sample_test\\input25.txt"));
//            System.setOut(new PrintStream(new FileOutputStream("your-output.txt")));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println();
        for (long i = 0; i < n; i++) {
            String input = scanner.next();
            long x,l,r ;
            switch (input){
                case "add" :
                    x  = scanner.nextLong();
                    bst.add(x) ;
                    break;
                case "del" :
                    x  = scanner.nextLong();
                    bst.delete(x);
                    break;
                case "find" :
                    x  = scanner.nextLong();
//                    System.out.print("output: ");
                    System.out.println(bst.find(x));
                    break;
                case "sum" :
                    l  = scanner.nextLong();
                    r  = scanner.nextLong();
//                    System.out.print("output: ");
                    System.out.println(bst.sum(bst.root, l, r));
            }
        }

    }
}





