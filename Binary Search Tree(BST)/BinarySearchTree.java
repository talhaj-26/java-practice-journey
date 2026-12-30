public class BinarySearchTree {

    private Node root;

    // Insert a Node
    private Node insert(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }
        if (value < current.data) {
            current.left = insert(current.left, value);
        } else if (value > current.data) {
            current.right = insert(current.right, value);
        }
        return current;
    }

    public void insert(int value) {
        root = insert(root, value);
    }

    // Search a Node
    private boolean search(Node current, int value) {
        if (current == null) {
            return false;
        }
        if (value == current.data) {
            return true;
        } else if (value < current.data) {
            return search(current.left, value);
        } else {
            return search(current.right, value);
        }
    }

    public boolean search(int value) {
        return search(root, value);
    }
}
