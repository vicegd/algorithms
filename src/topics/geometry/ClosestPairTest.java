package topics.geometry;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of ClosestPair</h2>
 *
 * @author vicegd
 */
@DisplayName("Closest Pair of Points")
class ClosestPairTest {
    @Test
    @DisplayName("Random points, compared with all the pairs")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 500; round++) {
            int n = 2 + random.nextInt(60);
            int[][] p = new int[n][];
            for (int i = 0; i < n; i++) p[i] = new int[] {random.nextInt(1000), random.nextInt(1000)};
            long best = Long.MAX_VALUE;
            for (int i = 0; i < n; i++)
                for (int j = 0; j < i; j++) {
                    long x = p[i][0] - p[j][0], y = p[i][1] - p[j][1];
                    best = Math.min(best, x * x + y * y);
                }
            assertEquals(best, ClosestPair.closest(p));
        }
    }
}
