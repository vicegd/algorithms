package topics.datastructures.trees;

/**
 * <h2>AVL Tree</h2>
 * <p>
 * A search tree in which the heights of the two sides of every node differ by at most 1. After each
 * addition, rotations repair the nodes of the path.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(log n)</code> to add, whatever the order of the values.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/advanced-data-structures/balanced-trees">Lesson at learnalgorithms.dev</a>
 */
public class AvlTree {
    AvlNode root = null;

    public void add(int value) {
        root = add(root, value);
    }

    // adds to the subtree of `node` and returns its new root
    private AvlNode add(AvlNode node, int value) {
        if (node == null) return new AvlNode(value);
        if (value < node.value) node.left = add(node.left, value);
        else if (value > node.value) node.right = add(node.right, value);
        return balance(node);
    }

    private AvlNode balance(AvlNode node) {
        update(node);
        int difference = height(node.left) - height(node.right);
        if (difference > 1) {                        // too tall on the left
            if (height(node.left.left) < height(node.left.right))
                node.left = rotateLeft(node.left);   // the tall part is in the middle
            return rotateRight(node);
        }
        if (difference < -1) {                       // too tall on the right
            if (height(node.right.right) < height(node.right.left))
                node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    private AvlNode rotateRight(AvlNode node) {
        AvlNode up = node.left;
        node.left = up.right;    // subtree B changes its parent
        up.right = node;
        update(node);
        update(up);
        return up;
    }

    private AvlNode rotateLeft(AvlNode node) {
        AvlNode up = node.right;
        node.right = up.left;
        up.left = node;
        update(node);
        update(up);
        return up;
    }

    private void update(AvlNode node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    public int height(AvlNode node) {
        return node == null ? -1 : node.height;
    }

    static class AvlNode {
        int value, height = 0;
        AvlNode left, right;
        AvlNode(int value) { this.value = value; }
    }
}
