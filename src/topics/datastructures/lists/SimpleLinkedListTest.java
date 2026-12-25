package topics.datastructures.lists;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of SimpleLinkedList</h2>
 *
 * @author vicegd
 */
@DisplayName("Singly Linked List")
class SimpleLinkedListTest {

    @Test
    @DisplayName("Add search and remove")
    void addSearchAndRemove() {
        var list = new SimpleLinkedList();
        for (int x : new int[] {31, 7, 12}) list.addFirst(x);
        assertEquals(List.of(12, 7, 31), list.toList());
        assertTrue(list.contains(31));
        assertFalse(list.contains(50));
        assertEquals(12, list.removeFirst());
        assertEquals(List.of(7, 31), list.toList());
    }

    @Test
    @DisplayName("Reverse")
    void reverse() {
        var list = new SimpleLinkedList();
        list.reverse();
        assertEquals(List.of(), list.toList());
        for (int x : new int[] {3, 2, 1}) list.addFirst(x);
        list.reverse();
        assertEquals(List.of(3, 2, 1), list.toList());
    }

    @Test
    @DisplayName("An empty list has nothing to remove")
    void anEmptyListHasNothingToRemove() {
        assertThrows(IllegalStateException.class, () -> new SimpleLinkedList().removeFirst());
    }
}
