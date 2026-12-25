package topics.datastructures.hashing;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Hash Set with Chaining</h2>
 * <p>
 * A set of integers. The remainder of each value gives its position in the table, and the
 * values that share a position (collisions) are kept in a short list.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Search, add and remove: <code>O(1)</code> on average, <code>O(n)</code> in the worst case.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/hash-tables">Lesson at learnalgorithms.dev</a>
 */
public class IntHashSet {

    private List<List<Integer>> table = newTable(7);
    private int size = 0;

    /** Creates an empty set. */
    public IntHashSet() { }

    /**
     * Checks whether a value is in the set.
     *
     * @param value value to look for
     * @return <code>true</code> if it is in the set
     */
    public boolean contains(int value) {
        return chain(value).contains(value);
    }

    /**
     * Adds a value.
     *
     * @param value value to add
     * @return <code>false</code> if it was already in the set
     */
    public boolean add(int value) {
        if (contains(value)) return false;    // no repetitions
        if (size == table.size()) grow();
        chain(value).add(value);
        size++;
        return true;
    }

    /**
     * Removes a value.
     *
     * @param value value to remove
     * @return <code>false</code> if it was not in the set
     */
    public boolean remove(int value) {
        if (!chain(value).remove(Integer.valueOf(value))) return false;
        size--;
        return true;
    }

    /**
     * Returns the number of values.
     *
     * @return number of values
     */
    public int size() {
        return size;
    }

    private List<Integer> chain(int value) {
        // floorMod: the position is not negative, even if the value is
        return table.get(Math.floorMod(value, table.size()));
    }

    private void grow() {
        List<List<Integer>> old = table;
        table = newTable(2 * old.size() + 1);
        for (List<Integer> chain : old)
            for (int value : chain)    // its position may change
                chain(value).add(value);
    }

    private static List<List<Integer>> newTable(int positions) {
        List<List<Integer>> chains = new ArrayList<>();
        for (int i = 0; i < positions; i++)
            chains.add(new ArrayList<>());
        return chains;
    }
}
