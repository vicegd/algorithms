package topics.datastructures.graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>Strongly Connected Components (Kosaraju)</h2>
 * <p>
 * Groups of nodes of a directed graph that can all reach each other: a depth-first search to know in which
 * order the nodes finish, and another one with the edges reversed.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + m)</code> for <code>n</code> nodes and <code>m</code> edges.</li>
 * <li>Space: <code>O(n + m)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/strongly-connected-components">Lesson at learnalgorithms.dev</a>
 */
public final class StrongComponents {
    private StrongComponents() { }

    /** For each node, the number of its component, in topological order. */
    public static int[] components(int[][] graph) {
        int n = graph.length;

        // 1. the order in which the nodes finish
        boolean[] visited = new boolean[n];
        List<Integer> finished = new ArrayList<>();
        for (int u = 0; u < n; u++)
            if (!visited[u]) finish(graph, u, visited, finished);

        // 2. the same graph with the edges reversed
        List<List<Integer>> reversed = new ArrayList<>();
        for (int u = 0; u < n; u++) reversed.add(new ArrayList<>());
        for (int u = 0; u < n; u++)
            for (int v : graph[u]) reversed.get(v).add(u);

        // 3. from the last to finish, each search is a component
        int[] component = new int[n];
        Arrays.fill(component, -1);
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            int u = finished.get(i);
            if (component[u] == -1) mark(reversed, u, count++, component);
        }
        return component;
    }

    private static void finish(int[][] graph, int u, boolean[] visited, List<Integer> finished) {
        visited[u] = true;
        for (int v : graph[u])
            if (!visited[v]) finish(graph, v, visited, finished);
        finished.add(u);
    }

    private static void mark(List<List<Integer>> reversed, int u, int number, int[] component) {
        component[u] = number;
        for (int v : reversed.get(u))
            if (component[v] == -1) mark(reversed, v, number, component);
    }
}
