package topics.datastructures.trees;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of SegmentTree</h2>
 *
 * @author vicegd
 */
@DisplayName("Segment Tree")
class SegmentTreeTest {
    @Test
    @DisplayName("Random changes and sizes, compared with looking at the whole range")
    void random() {
        var random = new Random(1);
        for (int n = 1; n < 40; n++) {
            int[] values = random.ints(n, 0, 100).toArray();
            var tree = new SegmentTree(values.clone());
            for (int step = 0; step < 100; step++) {
                int i = random.nextInt(n);
                values[i] = random.nextInt(100);
                tree.set(i, values[i]);
                int from = random.nextInt(n), to = from + random.nextInt(n - from);
                assertEquals(Arrays.stream(values, from, to + 1).min().getAsInt(), tree.min(from, to));
            }
        }
    }
}
