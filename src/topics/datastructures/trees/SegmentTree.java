package topics.datastructures.trees;

/**
 * <h2>Segment Tree</h2>
 * <p>
 * The minimum of any range of values that change. Each node has the result of a group, and its children,
 * those of its two halves.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n)</code> to build it, <code>O(log n)</code> to change a value and to ask about a range.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/advanced-data-structures/fenwick-and-segment-trees#the-segment-tree">Lesson at learnalgorithms.dev</a>
 */
public class SegmentTree {
    private final int n;
    private final int[] tree;

    public SegmentTree(int[] values) {
        n = values.length;
        tree = new int[2 * n];
        System.arraycopy(values, 0, tree, n, n);    // the leaves
        for (int i = n - 1; i > 0; i--)
            tree[i] = Math.min(tree[2 * i], tree[2 * i + 1]);
    }

    public void set(int position, int value) {
        int i = position + n;
        tree[i] = value;
        for (i /= 2; i > 0; i /= 2)
            tree[i] = Math.min(tree[2 * i], tree[2 * i + 1]);
    }

    // from `from` to `to`, both included
    public int min(int from, int to) {
        int best = Integer.MAX_VALUE;
        int left = from + n, right = to + n + 1;    // right is not included
        while (left < right) {
            if (left % 2 == 1) best = Math.min(best, tree[left++]);     // a right child: its parent sticks out
            if (right % 2 == 1) best = Math.min(best, tree[--right]);
            left /= 2;
            right /= 2;
        }
        return best;
    }

    // the minimum of any range, with changes; positions from 0 to n - 1
}
