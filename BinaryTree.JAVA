public class BinaryTree {
    public static class Node {
        int data;
        Node left, right;
 
        public Node(int item) {
            data = item;
            left = right = null;
        }
    }
 
    public Node root;
 
    public BinaryTree() {
        root = null;
    }
 
    public void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.data + " ");
            inOrder(node.right);
        }
    }
 
    public void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }
 
    public void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.data + " ");
        }
    }
 
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
 
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);
 
        System.out.println("In-order traversal of binary tree is - ");
        tree.inOrder(tree.root);
 
        System.out.println("\nPre-order traversal of binary tree is - ");
        tree.preOrder(tree.root);
 
        System.out.println("\nPost-order traversal of binary tree is - ");
        tree.postOrder(tree.root);
    }
}

