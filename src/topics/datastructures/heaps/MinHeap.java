package topics.datastructures.heaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Binary Min-Heap</h2>
 * <p>
 * A priority queue of integers. Each node is smaller than or equal to its children, and the
 * tree is stored in an array: the children of position i are at 2i + 1 and 2i + 2.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Add and remove the smallest: <code>O(log n)</code>.</li>
 * <li>See the smallest: <code>O(1)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/heaps">Lesson at learnalgorithms.dev</a>
 */
public class MinHeap {

    private final List<Integer> items = new ArrayList<>();

    /** Creates an empty heap. */
    public MinHeap() { }

    /**
     * Checks whether the heap has no elements.
     *
     * @return <code>true</code> if it is empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Adds an element at the end, and moves it up to its place.
     *
     * @param value element to add
     */
    public void add(int value) {
        items.add(value);
        int i = items.size() - 1;
        while (i > 0 && items.get(i) < items.get((i - 1) / 2)) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    /**
     * Returns the smallest element without removing it.
     *
     * @return the smallest element
     * @throws IllegalStateException if the heap is empty
     */
    public int min() {
        if (items.isEmpty()) throw new IllegalStateException("empty heap");
        return items.get(0);
    }

    /**
     * Removes the smallest element: the last one takes its place and moves down.
     *
     * @return the element removed
     * @throws IllegalStateException if the heap is empty
     */
    public int removeMin() {
        int min = min();
        int last = items.remove(items.size() - 1);
        if (!items.isEmpty()) {
            items.set(0, last);
            goDown(0);
        }
        return min;
    }

    /**
     * Returns a copy of the internal array, level by level.
     *
     * @return elements of the heap (not sorted)
     */
    public List<Integer> toList() {
        return List.copyOf(items);
    }

    private void goDown(int i) {
        while (true) {
            int smallest = i;
            for (int child = 2 * i + 1; child <= 2 * i + 2; child++)
                if (child < items.size() && items.get(child) < items.get(smallest))
                    smallest = child;
            if (smallest == i) return;    // it is in its place
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int i, int j) {
        int t = items.get(i);
        items.set(i, items.get(j));
        items.set(j, t);
    }
}
