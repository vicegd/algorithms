package topics.greedy.shortestpaths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * <h2>Dijkstra's Algorithm</h2>
 * <p>
 * Finds the shortest paths from one node to all the others in a graph without negative
 * weights. At each step it takes the closest pending node, whose distance is then final,
 * and improves the distances of its neighbors.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(m log n)</code> for <code>n</code> nodes and <code>m</code> edges, plus <code>O(n)</code> to prepare the arrays.</li>
 * <li>Space: <code>O(n + m)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/greedy-algorithms/shortest-paths">Lesson at learnalgorithms.dev</a>
 */
public class Dijkstra {

    /** Distance of the nodes that cannot be reached. */
    public static final int INF = Integer.MAX_VALUE;

    private record Pending(int distance, int node) { }

    private final int[] distance;
    private final int[] previous;

    /**
     * Calculates the shortest paths from a node.
     *
     * @param graph <code>graph[u]</code> has the edges of node u, as pairs {v, weight}
     * @param start node where the paths start
     * @throws IllegalArgumentException if a weight is negative
     */
    public Dijkstra(int[][][] graph, int start) {
        distance = new int[graph.length];
        previous = new int[graph.length];
        Arrays.fill(distance, INF);
        Arrays.fill(previous, -1);
        distance[start] = 0;

        var pending = new PriorityQueue<Pending>((a, b) -> Integer.compare(a.distance(), b.distance()));
        pending.add(new Pending(0, start));
        while (!pending.isEmpty()) {
            Pending closest = pending.poll();
            int u = closest.node();
            if (closest.distance() > distance[u]) continue;    // an old pair
            for (int[] edge : graph[u]) {
                int v = edge[0];
                int weight = edge[1];
                if (weight < 0) throw new IllegalArgumentException("negative weight: " + weight);
                if (distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                    previous[v] = u;
                    pending.add(new Pending(distance[v], v));
                }
            }
        }
    }

    /**
     * Returns the distance to a node.
     *
     * @param node destination
     * @return length of the shortest path, or {@link #INF} if there is none
     */
    public int distanceTo(int node) {
        return distance[node];
    }

    /**
     * Rebuilds the shortest path to a node.
     *
     * @param node destination
     * @return nodes of the path, both ends included, or an empty list if there is none
     */
    public List<Integer> pathTo(int node) {
        var path = new ArrayList<Integer>();
        if (distance[node] == INF) return path;
        for (int u = node; u != -1; u = previous[u])
            path.add(u);
        Collections.reverse(path);
        return path;
    }
}
