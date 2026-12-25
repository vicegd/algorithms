package topics.datastructures.trees;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Binary Search Tree</h2>
 * <p>
 * A tree in which the values on the left of each node are smaller than it, and the ones on the
 * right are larger. It does not balance itself, so its shape depends on the order of arrival.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Search and add: <code>O(h)</code>, where <code>h</code> is the height: <code>O(log n)</code> if the tree is balanced, <code>O(n)</code> if it degenerates.</li>
 * <li>Traversal in order: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/trees-and-graphs/trees">Lesson at learnalgorithms.dev</a>
 */
public class BinarySearchTree {

    private static final class Node {
        private final int value;
        private Node left;
        private Node right;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node root = null;

    /** Creates an empty tree. */
    public BinarySearchTree() { }

    /**
     * Checks whether a value is in the tree.
     *
     * @param value value to look for
     * @return <code>true</code> if it is in the tree
     */
    public boolean contains(int value) {
        Node node = root;
        while (node != null) {
            if (value == node.value) return true;
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    /**
     * Adds a value; a repeated value changes nothing.
     *
     * @param value value to add
     */
    public void add(int value) {
        root = add(root, value);
    }

    private static Node add(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = add(node.left, value);
        else if (value > node.value) node.right = add(node.right, value);
        return node;
    }

    /**
     * Returns the values in ascending order.
     *
     * @return sorted list of values
     */
    public List<Integer> inOrder() {
        var result = new ArrayList<Integer>();
        inOrder(root, result);
        return result;
    }

    private static void inOrder(Node node, List<Integer> result) {
        if (node == null) return;
        inOrder(node.left, result);
        result.add(node.value);
        inOrder(node.right, result);
    }

    /**
     * Returns the depth of the deepest node.
     *
     * @return height of the tree, or -1 if it is empty
     */
    public int height() {
        return height(root);
    }

    private static int height(Node node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
