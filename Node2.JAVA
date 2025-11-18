public class AVLTree {
 private Node root;
 public AVLTree() {
 this.root = null;
 }
 private class Node2 {
 int data;
 int height;
 Node left;
 Node right;
 public Node(int data) {
 this.data = data;
 this.height = 1;
 this.left = null;
 this.right = null;
 }
 }
 public int height(Node node) {
 return node == null ? 0 : node.height;
 }
 public int getBalance(Node node) {
 return node == null ? 0 : height(node.left) - height(node.right);
 }
 public Node rightRotate(Node y) {
 Node x = y.left;
 T2 = x.right;
 x.right = y;
 y.left = T2;
 y.height = 1 + Math.max(height(y.left), height(y.right));
 x.height = 1 + Math.max(height(x.left), height(x.right));
 return x;
 }
 public Node leftRotate(Node x) {
 Node y = x.right;
 T2 = y.left;
 y.left = x;
 x.right = T2;
 x.height = 1 + Math.max(height(x.left), height(x.right));
 y.height = 1 + Math.max(height(y.left), height(y.right));
 return y;
 }
 public void insert(int data) {
 root = insert(root, data);
 }
 private Node insert(Node node, int data) {
 if (node == null) {
 return new Node(data);
 } else if (data < node.data) {
 node.left = insert(node.left, data);
 } else {
 node.right = insert(node.right, data);
 }
 node.height = 1 + Math.max(height(node.left), height(node.right));
 int balance = getBalance(node);
 if (balance > 1 && data < node.left.data) {
 return rightRotate(node);
 }
 if (balance < -1 && data > node.right.data) {
 return leftRotate(node);
 }
 if (balance > 1 && data > node.left.data) {
 node.left = leftRotate(node.left);
 return rightRotate(node);
 }
 if (balance < -1 && data < node.right.data) {
 node.right = rightRotate(node.right);
 return leftRotate(node);
 }
 return node;
 }
 public void preOrder(Node node) {
 if (node != null) {
 System.out.print(node.data + " ");
 preOrder(node.left);
 preOrder(node.right);
 }
 }
 public static void main(String[] args) {
 AVLTree tree = new AVLTree();
 tree.insert(3);
 tree.insert(2);
 tree.insert(1);
 tree.insert(5);
 tree.insert(4);
 tree.insert(6);
 tree.insert(7);
 tree.insert(9);
 tree.insert(8);
 System.out.println("Preorder traversal of the constructed AVL tree is");
 tree.preOrder(tree.root);
 }
}
