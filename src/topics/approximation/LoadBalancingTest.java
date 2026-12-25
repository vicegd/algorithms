package topics.approximation;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of LoadBalancing</h2>
 *
 * @author vicegd
 */
@DisplayName("Sharing Work")
class LoadBalancingTest {
    @Test
    @DisplayName("The tasks of the lesson, and sorted")
    void lesson() {
        assertEquals(8, LoadBalancing.share(new int[] {2, 3, 4, 6, 2, 2}, 3));
        assertEquals(7, LoadBalancing.share(new int[] {6, 4, 3, 2, 2, 2}, 3));
    }

    @Test
    @DisplayName("Never more than twice the lower bound")
    void guarantee() {
        var random = new Random(1);
        for (int round = 0; round < 1000; round++) {
            int machines = 1 + random.nextInt(5);
            int[] tasks = random.ints(1 + random.nextInt(12), 1, 20).toArray();
            int total = Arrays.stream(tasks).sum(), longest = Arrays.stream(tasks).max().getAsInt();
            assertTrue(LoadBalancing.share(tasks, machines) <= 2 * Math.max((total + machines - 1) / machines, longest));
        }
    }
}
