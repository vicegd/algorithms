package topics.datastructures.queues;

import java.util.ArrayDeque;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of CircularQueue</h2>
 *
 * @author vicegd
 */
@DisplayName("Queue on a Circular Array")
class CircularQueueTest {

    @Test
    @DisplayName("First in first out while the array goes round and grows")
    void firstInFirstOutWhileTheArrayGoesRoundAndGrows() {
        var queue = new CircularQueue();
        var expected = new ArrayDeque<Integer>();
        var random = new Random(1);
        for (int i = 0; i < 10_000; i++) {
            if (expected.isEmpty() || random.nextInt(3) > 0) {
                queue.enqueue(i);
                expected.add(i);
            } else {
                assertEquals(expected.peek(), queue.front());
                assertEquals(expected.poll(), queue.dequeue());
            }
            assertEquals(expected.size(), queue.size());
        }
    }

    @Test
    @DisplayName("An empty queue has nothing to remove")
    void anEmptyQueueHasNothingToRemove() {
        assertThrows(IllegalStateException.class, () -> new CircularQueue().dequeue());
    }
}
