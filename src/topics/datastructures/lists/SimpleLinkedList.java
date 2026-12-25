package topics.datastructures.lists;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Singly Linked List</h2>
 * <p>
 * A list made of nodes: each one holds a value and a reference to the next node.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Add or remove at the beginning: <code>O(1)</code>.</li>
 * <li>Search for a value: <code>O(n)</code>.</li>
 * <li>Reverse: <code>O(n)</code> time and <code>O(1)</code> extra memory.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/arrays-and-linked-lists">Lesson at learnalgorithms.dev</a>
 */
public class SimpleLinkedList {

    private static final class Node {
        private final int value;
        private Node next;

        private Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head = null;

    /** Creates an empty list. */
    public SimpleLinkedList() { }

    /**
     * Adds an element at the beginning.
     *
     * @param value element to add
     */
    public void addFirst(int value) {
        head = new Node(value, head);
    }

    /**
     * Removes the first element.
     *
     * @return the element removed
     * @throws IllegalStateException if the list is empty
     */
    public int removeFirst() {
        if (head == null) throw new IllegalStateException("empty list");
        int value = head.value;
        head = head.next;
        return value;
    }

    /**
     * Checks whether a value is in the list.
     *
     * @param value value to look for
     * @return <code>true</code> if it is in the list
     */
    public boolean contains(int value) {
        for (Node node = head; node != null; node = node.next)
            if (node.value == value) return true;
        return false;
    }

    /** Reverses the list by changing only the references. */
    public void reverse() {
        Node previous = null;
        Node node = head;
        while (node != null) {
            Node next = node.next;    // saved, or the rest would be lost
            node.next = previous;
            previous = node;
            node = next;
        }
        head = previous;
    }

    /**
     * Copies the values to a standard list, in order.
     *
     * @return list with the values
     */
    public List<Integer> toList() {
        var result = new ArrayList<Integer>();
        for (Node node = head; node != null; node = node.next)
            result.add(node.value);
        return result;
    }
}
