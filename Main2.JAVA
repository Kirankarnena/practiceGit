class Node {
    int data;
    Node next;
    Node left, right;
 
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.next = null;
    }
}
 
class BinaryTree {
    Node root;
 
    BinaryTree() {
        this.root = null;
    }
 
    void insert(int data) {
        if (this.root == null) {
            this.root = new Node(data);
        } else {
            this._insert(data, this.root);
        }
    }
 
    void _insert(int data, Node node) {
        if (data < node.data) {
            if (node.left == null) {
                node.left = new Node(data);
            } else {
                this._insert(data, node.left);
            }
        } else {
            if (node.right == null) {
                node.right = new Node(data);
            } else {
                this._insert(data, node.right);
            }
        }
    }
 
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
}
 
public class Main2 {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
 
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);
 
        tree.inorder(tree.root);
    }
}
