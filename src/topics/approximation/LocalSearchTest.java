package topics.approximation;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of LocalSearch</h2>
 *
 * @author vicegd
 */
@DisplayName("Local Search")
class LocalSearchTest {
    @Test
    @DisplayName("2-opt visits all the cities and never makes the tour longer")
    void twoOpt() {
        var random = new Random(1);
        for (int round = 0; round < 50; round++) {
            int[][] distance = map(random, 40);
            int[] start = IntStream.range(0, 40).toArray(), tour = start.clone();
            LocalSearch.twoOpt(distance, tour);
            assertEquals(40, Arrays.stream(tour).distinct().count());
            assertTrue(length(distance, tour) < length(distance, start));
        }
    }

    @Test
    @DisplayName("With eight cities, annealing finds the best tour")
    void anneal() {
        var random = new Random(1);
        for (int round = 0; round < 20; round++) {
            int[][] distance = map(random, 8);
            int[] tour = LocalSearch.anneal(distance, IntStream.range(0, 8).toArray(), 50_000, 300, 1, random);
            assertEquals(8, Arrays.stream(tour).distinct().count());
            assertEquals(topics.dynamic.tsp.HeldKarp.shortestTour(distance), length(distance, tour));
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
