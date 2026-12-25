package topics.datastructures.trees;

/**
 * <h2>Fenwick Tree</h2>
 * <p>
 * Sums of ranges of values that change. Each position keeps the sum of a group whose size is the last 1 of
 * its number in binary.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(log n)</code> to change a value and to add up a range.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/advanced-data-structures/fenwick-and-segment-trees#the-fenwick-tree">Lesson at learnalgorithms.dev</a>
 */
public class FenwickTree {
    private final long[] tree;    // position 0 is not used

    public FenwickTree(int n) { tree = new long[n + 1]; }

    // adds `amount` to the value at position i, from 1 to n
    public void add(int i, long amount) {
        for (; i < tree.length; i += i & -i) tree[i] += amount;
    }

    // sum of the first i values
    public long sum(int i) {
        long total = 0;
        for (; i > 0; i -= i & -i) total += tree[i];
        return total;
    }

    // sum from position `from` to position `to`, both included
    public long sum(int from, int to) { return sum(to) - sum(from - 1); }
}
