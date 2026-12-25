package topics.approximation;

import java.util.Random;

/**
 * <h2>Local Search for the Traveling Salesman</h2>
 * <p>
 * Improves a complete tour changing two edges at a time: 2-opt, until there is no better neighbor, and
 * simulated annealing, which sometimes accepts a worse one to get out of a local optimum.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n^2)</code> for each round of 2-opt; annealing, the number of steps, with up to <code>O(n)</code> each.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/randomness-and-approximation/local-search">Lesson at learnalgorithms.dev</a>
 */
public final class LocalSearch {
    private LocalSearch() { }

    /** Improves the tour until no change of two edges makes it shorter. */
    public static void twoOpt(int[][] distance, int[] tour) {
        int n = tour.length;
        boolean improved = true;
        while (improved) {
            improved = false;
            for (int i = 0; i < n - 2; i++)
                for (int j = i + 2; j < n; j++) {
                    int a = tour[i], b = tour[i + 1];
                    int c = tour[j], d = tour[(j + 1) % n];
                    // a-b and c-d are replaced by a-c and b-d
                    if (distance[a][c] + distance[b][d] < distance[a][b] + distance[c][d]) {
                        reverse(tour, i + 1, j);
                        improved = true;
                    }
                }
        }
    }

    private static void reverse(int[] tour, int from, int to) {
        for (; from < to; from++, to--) {
            int previous = tour[from];
            tour[from] = tour[to];
            tour[to] = previous;
        }
    }

    /** Returns the best tour found; the temperature goes down from `hot` to `cold`. */
    public static int[] anneal(int[][] distance, int[] start, int steps, double hot, double cold, Random random) {
        int[] tour = start.clone(), best = start.clone();
        int n = tour.length;
        long extra = 0;    // cost of the current tour, compared with the best one
        for (int step = 0; step < steps; step++) {
            double temperature = hot * Math.pow(cold / hot, (double) step / steps);
            int i = random.nextInt(n - 2), j = i + 2 + random.nextInt(n - i - 2);
            int a = tour[i], b = tour[i + 1], c = tour[j], d = tour[(j + 1) % n];
            int change = distance[a][c] + distance[b][d] - distance[a][b] - distance[c][d];
            // better: always; worse: sometimes, and less and less
            if (change <= 0 || random.nextDouble() < Math.exp(-change / temperature)) {
                for (int from = i + 1, to = j; from < to; from++, to--) {
                    int previous = tour[from];
                    tour[from] = tour[to];
                    tour[to] = previous;
                }
                extra += change;
                if (extra < 0) {
                    extra = 0;
                    best = tour.clone();
                }
            }
        }
        return best;
    }
}
