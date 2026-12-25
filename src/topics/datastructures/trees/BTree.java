package topics.datastructures.trees;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>B-Tree</h2>
 * <p>
 * A search tree with many keys per node, for data on a disk. A node that is too full splits in two, and its
 * middle key goes up, so all the leaves are always at the same depth.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(log n)</code> to search and to add; in a disk, one page per level.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/advanced-data-structures/b-trees-and-indexes">Lesson at learnalgorithms.dev</a>
 */
public class BTree {
    static final int MAX = 4;    // keys per node; in a database, hundreds
    BNode root = new BNode();

    public boolean contains(int key) {
        BNode node = root;
        while (true) {
            int i = position(node, key);
            if (i < node.keys.size() && node.keys.get(i) == key) return true;
            if (node.children.isEmpty()) return false;
            node = node.children.get(i);    // one more page
        }
    }

    public void add(int key) {
        add(root, key);
        if (root.keys.size() > MAX) {       // the root is too full: one more level
            BNode newRoot = new BNode();
            newRoot.children.add(root);
            split(newRoot, 0);
            root = newRoot;
        }
    }

    private void add(BNode node, int key) {
        int i = position(node, key);
        if (i < node.keys.size() && node.keys.get(i) == key) return;    // already there
        if (node.children.isEmpty()) {
            node.keys.add(i, key);
        } else {
            add(node.children.get(i), key);
            if (node.children.get(i).keys.size() > MAX) split(node, i);
        }
    }

    // splits the child i of `parent`; its middle key goes up
    private void split(BNode parent, int i) {
        BNode left = parent.children.get(i), right = new BNode();
        int middle = left.keys.size() / 2;
        parent.keys.add(i, left.keys.get(middle));
        parent.children.add(i + 1, right);
        moveFrom(left.keys, middle + 1, right.keys);
        left.keys.remove(middle);
        if (!left.children.isEmpty()) moveFrom(left.children, middle + 1, right.children);
    }

    // moves the elements from position `start` to another list
    private <T> void moveFrom(List<T> list, int start, List<T> other) {
        List<T> tail = list.subList(start, list.size());
        other.addAll(tail);
        tail.clear();
    }

    // first position whose key is not smaller (in a database, with binary search)
    private int position(BNode node, int key) {
        int i = 0;
        while (i < node.keys.size() && node.keys.get(i) < key) i++;
        return i;
    }

    static class BNode {
        List<Integer> keys = new ArrayList<>();
        List<BNode> children = new ArrayList<>();    // empty in a leaf
    }
}
