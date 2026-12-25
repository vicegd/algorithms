package topics.datastructures.trees;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of FenwickTree</h2>
 *
 * @author vicegd
 */
@DisplayName("Fenwick Tree")
class FenwickTreeTest {
    @Test
    @DisplayName("The example of the lesson")
    void lesson() {
        int[] values = {3, 1, 4, 1, 5, 9, 2, 6};
        var tree = new FenwickTree(8);
        for (int i = 0; i < 8; i++) tree.add(i + 1, values[i]);
        assertEquals(25, tree.sum(7));
        assertEquals(19, tree.sum(3, 6));
    }

    @Test
    @DisplayName("Random changes, compared with adding up")
    void random() {
        var random = new Random(1);
        long[] values = new long[101];
        var tree = new FenwickTree(100);
        for (int step = 0; step < 5000; step++) {
            int i = 1 + random.nextInt(100), amount = random.nextInt(200) - 100;
            values[i] += amount;
            tree.add(i, amount);
            int from = 1 + random.nextInt(100), to = from + random.nextInt(101 - from);
            assertEquals(Arrays.stream(values, from, to + 1).sum(), tree.sum(from, to));
        }
    }
}
