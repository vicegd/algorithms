package topics.approximation;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of TourFromTree</h2>
 *
 * @author vicegd
 */
@DisplayName("Traveling Salesman from the Spanning Tree")
class TourFromTreeTest {
    @Test
    @DisplayName("Visits all the cities, and is never more than twice the best tour")
    void guarantee() {
        var random = new Random(1);
        for (int round = 0; round < 100; round++) {
            int n = 3 + random.nextInt(6);
            int[][] distance = map(random, n);
            int[] tour = TourFromTree.tour(distance).stream().mapToInt(u -> u).toArray();
            assertEquals(n, Arrays.stream(tour).distinct().count());
            assertTrue(length(distance, tour) <= 2 * topics.dynamic.tsp.HeldKarp.shortestTour(distance));
        }
    }

    /** Cities on a map. Rounding up keeps the triangle inequality. */
    static int[][] map(Random random, int n) {
        int[] x = random.ints(n, 0, 1000).toArray(), y = random.ints(n, 0, 1000).toArray();
        int[][] distance = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) distance[i][j] = (int) Math.ceil(Math.hypot(x[i] - x[j], y[i] - y[j]));
        return distance;
    }

    static int length(int[][] distance, int[] tour) {
        int total = 0;
        for (int i = 0; i < tour.length; i++) total += distance[tour[i]][tour[(i + 1) % tour.length]];
        return total;
    }
}
