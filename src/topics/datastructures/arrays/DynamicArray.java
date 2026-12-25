package topics.datastructures.arrays;

import java.util.Arrays;

/**
 * <h2>Dynamic Array</h2>
 * <p>
 * A list of integers stored in an array that doubles its size when it is full.
 * The class counts the elements copied, to show that the cost of adding is amortized.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Read or write by position: <code>O(1)</code>.</li>
 * <li>Add at the end: amortized <code>O(1)</code>.</li>
 * <li>Insert or remove at any other position: <code>O(n)</code>, because the elements move.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/arrays-and-linked-lists">Lesson at learnalgorithms.dev</a>
 */
public class DynamicArray {

    private int[] items = new int[1];
    private int size = 0;
    private long copies = 0;

    /** Creates an empty array. */
    public DynamicArray() { }

    /**
     * Adds an element at the end.
     *
     * @param value element to add
     */
    public void add(int value) {
        insert(size, value);
    }

    /**
     * Inserts an element and moves the ones after it one position to the right.
     *
     * @param position position of the new element, from 0 to <code>size()</code>
     * @param value    element to insert
     */
    public void insert(int position, int value) {
        if (position < 0 || position > size) throw new IndexOutOfBoundsException(position);
        if (size == items.length) grow();
        for (int i = size; i > position; i--)
            items[i] = items[i - 1];
        items[position] = value;
        size++;
    }

    /**
     * Removes an element and moves the ones after it one position to the left.
     *
     * @param position position of the element
     * @return the element removed
     */
    public int remove(int position) {
        int value = get(position);
        for (int i = position; i < size - 1; i++)
            items[i] = items[i + 1];
        size--;
        return value;
    }

    /**
     * Reads an element.
     *
     * @param position position of the element
     * @return the element
     */
    public int get(int position) {
        if (position < 0 || position >= size) throw new IndexOutOfBoundsException(position);
        return items[position];
    }

    /**
     * Returns the number of elements.
     *
     * @return number of elements
     */
    public int size() {
        return size;
    }

    /**
     * Returns how many elements have been copied because the array was full.
     *
     * @return number of copies
     */
    public long copies() {
        return copies;
    }

    private void grow() {
        copies += size;
        items = Arrays.copyOf(items, 2 * items.length);
    }
}
