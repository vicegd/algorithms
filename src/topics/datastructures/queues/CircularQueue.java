package topics.datastructures.queues;

/**
 * <h2>Queue on a Circular Array</h2>
 * <p>
 * A FIFO queue of integers on an array. The elements never move: the position of the front
 * advances, and the free positions at the start of the array are used again.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><code>enqueue</code>: amortized <code>O(1)</code>.</li>
 * <li><code>dequeue</code> and <code>front</code>: <code>O(1)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/stacks-and-queues">Lesson at learnalgorithms.dev</a>
 */
public class CircularQueue {

    private int[] items = new int[4];
    private int head = 0;
    private int size = 0;

    /** Creates an empty queue. */
    public CircularQueue() { }

    /**
     * Adds an element at the back.
     *
     * @param value element to add
     */
    public void enqueue(int value) {
        if (size == items.length) grow();
        items[(head + size) % items.length] = value;
        size++;
    }

    /**
     * Removes the element at the front.
     *
     * @return the element removed
     * @throws IllegalStateException if the queue is empty
     */
    public int dequeue() {
        int value = front();
        head = (head + 1) % items.length;
        size--;
        return value;
    }

    /**
     * Returns the element at the front without removing it.
     *
     * @return the oldest element
     * @throws IllegalStateException if the queue is empty
     */
    public int front() {
        if (size == 0) throw new IllegalStateException("empty queue");
        return items[head];
    }

    /**
     * Returns the number of elements.
     *
     * @return number of elements
     */
    public int size() {
        return size;
    }

    private void grow() {
        int[] larger = new int[2 * items.length];
        for (int i = 0; i < size; i++)
            larger[i] = items[(head + i) % items.length];
        items = larger;
        head = 0;
    }
}
