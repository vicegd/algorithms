package topics.dynamic.tsp;

import java.util.Arrays;

/**
 * <h2>Traveling Salesman with Subsets (Held-Karp)</h2>
 * <p>
 * The shortest tour through all the cities. All that matters about a route is which cities it has visited,
 * and where it is now. The sets are numbers, with one bit per city.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(2^n * n^2)</code>.</li>
 * <li>Space: <code>O(2^n * n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/dynamic-programming/intervals-subsets-and-trees#subsets-the-traveling-salesman">Lesson at learnalgorithms.dev</a>
 */
public final class HeldKarp {
    private HeldKarp() { }

    /** The length of the shortest tour through all the cities. */
    public static int shortestTour(int[][] distance) {
        int n = distance.length, all = (1 << n) - 1;
        final int NONE = Integer.MAX_VALUE / 2;
        // best[set][v]: from city 0, through all the set, ending in v
        int[][] best = new int[1 << n][n];
        for (int[] row : best) Arrays.fill(row, NONE);
        best[1][0] = 0;    // only city 0
        for (int set = 1; set <= all; set++)
            for (int u = 0; u < n; u++) {
                if (best[set][u] == NONE) continue;
                for (int v = 0; v < n; v++)
                    if ((set >> v & 1) == 0) {    // go from u to a new city, v
                        int next = set | 1 << v;
                        best[next][v] = Math.min(best[next][v], best[set][u] + distance[u][v]);
                    }
            }
        int shortest = NONE;
        for (int v = 0; v < n; v++)    // and back home
            shortest = Math.min(shortest, best[all][v] + distance[v][0]);
        return shortest;
    }
}
