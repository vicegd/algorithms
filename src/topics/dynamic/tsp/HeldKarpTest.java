package topics.dynamic.tsp;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of HeldKarp</h2>
 *
 * @author vicegd
 */
@DisplayName("Held-Karp")
class HeldKarpTest {
    @Test
    @DisplayName("Random distances, compared with all the orders")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 100; round++) {
            int n = 2 + random.nextInt(6);
            int[][] distance = new int[n][n];
            for (int[] row : distance) Arrays.setAll(row, i -> 1 + random.nextInt(50));
            assertEquals(bruteForce(distance, 0, 1, 1), HeldKarp.shortestTour(distance));
        }
    }

    private static int bruteForce(int[][] distance, int last, int visited, int count) {
        if (count == distance.length) return distance[last][0];
        int best = Integer.MAX_VALUE;
        for (int v = 0; v < distance.length; v++)
            if ((visited >> v & 1) == 0)
                best = Math.min(best, distance[last][v] + bruteForce(distance, v, visited | 1 << v, count + 1));
        return best;
    }
}
