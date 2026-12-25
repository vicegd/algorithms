package topics.datastructures.graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * <h2>Maximum Flow (Edmonds-Karp)</h2>
 * <p>
 * Sends as much as possible from a source to a sink: looks for the shortest path with free space, uses it,
 * and allows the next ones to undo it.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n * m * n^2)</code> with this matrix of capacities.</li>
 * <li>Space: <code>O(n^2)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/maximum-flow">Lesson at learnalgorithms.dev</a>
 */
public final class MaximumFlow {
    private MaximumFlow() { }

    /** Capacity[u][v]: how much fits from u to v (0 if there is no edge). */
    public static int maximumFlow(int[][] capacity, int source, int sink) {
        int n = capacity.length;
        int[][] free = new int[n][];    // the residual network
        for (int u = 0; u < n; u++) free[u] = capacity[u].clone();

        int total = 0;
        while (true) {
            // the shortest path with free space, with a breadth-first search
            int[] previous = new int[n];
            Arrays.fill(previous, -1);
            previous[source] = source;
            Queue<Integer> queue = new ArrayDeque<>(List.of(source));
            while (!queue.isEmpty() && previous[sink] == -1) {
                int u = queue.poll();
                for (int v = 0; v < n; v++)
                    if (previous[v] == -1 && free[u][v] > 0) {
                        previous[v] = u;
                        queue.add(v);
                    }
            }
            if (previous[sink] == -1) return total;    // there is no path: it is the maximum

            // as much as fits through its narrowest edge
            int amount = Integer.MAX_VALUE;
            for (int v = sink; v != source; v = previous[v])
                amount = Math.min(amount, free[previous[v]][v]);
            for (int v = sink; v != source; v = previous[v]) {
                free[previous[v]][v] -= amount;
                free[v][previous[v]] += amount;    // it can be returned
            }
            total += amount;
        }
    }
}
