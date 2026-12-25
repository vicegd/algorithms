package topics.datastructures.heaps;

import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of MinHeap</h2>
 *
 * @author vicegd
 */
@DisplayName("Binary Min-Heap")
class MinHeapTest {

    @Test
    @DisplayName("Trace of the lesson")
    void traceOfTheLesson() {
        var heap = new MinHeap();
        for (int x : new int[] {2, 5, 3, 9, 6, 8}) heap.add(x);
        heap.add(1);
        assertEquals(List.of(1, 5, 2, 9, 6, 8, 3), heap.toList());
        assertEquals(1, heap.removeMin());
        assertEquals(List.of(2, 5, 3, 9, 6, 8), heap.toList());
    }

    @Test
    @DisplayName("Same behavior as PriorityQueue")
    void sameBehaviorAsPriorityqueue() {
        var heap = new MinHeap();
        var expected = new PriorityQueue<Integer>();
        var random = new Random(1);
        for (int i = 0; i < 20_000; i++) {
            if (expected.isEmpty() || random.nextInt(3) > 0) {
                int value = random.nextInt(1000);
                heap.add(value);
                expected.add(value);
            } else assertEquals(expected.poll(), heap.removeMin());
        }
        while (!expected.isEmpty()) assertEquals(expected.poll(), heap.removeMin());
        assertTrue(heap.isEmpty());
    }

    @Test
    @DisplayName("An empty heap has nothing to remove")
    void anEmptyHeapHasNothingToRemove() {
        assertThrows(IllegalStateException.class, () -> new MinHeap().removeMin());
    }
}
