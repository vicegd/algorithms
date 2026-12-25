package topics.dynamic.bellmanford;

import java.util.Arrays;
import java.util.Optional;

/**
 * <h2>Bellman-Ford Algorithm</h2>
 * <p>
 * Finds the shortest paths from one node, also with negative weights. After round
 * <code>k</code>, the distances are at least as good as those of the best paths with at most
 * <code>k</code> edges; if round <code>n</code> still improves something, there is a negative cycle.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n * m)</code> for <code>n</code> nodes and <code>m</code> edges.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/dynamic-programming/shortest-paths">Lesson at learnalgorithms.dev</a>
 */
public final class BellmanFord {

    /** Distance of the nodes that cannot be reached. */
    public static final int INF = Integer.MAX_VALUE;

    private BellmanFord() { }

    /**
     * Calculates the distances from a node.
     *
     * @param n     number of nodes
     * @param edges edges, as {u, v, weight}
     * @param start node where the paths start
     * @return distance to each node, or empty if a negative cycle can be reached
     */
    public static Optional<int[]> distances(int n, int[][] edges, int start) {
        int[] distance = new int[n];
        Arrays.fill(distance, INF);
        distance[start] = 0;
        for (int round = 1; round <= n; round++) {
            boolean changed = false;
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int weight = edge[2];
                if (distance[u] != INF && distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                    changed = true;
                }
            }
            if (!changed) return Optional.of(distance);
        }
        return Optional.empty();    // still improving: negative cycle
    }
}
