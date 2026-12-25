package topics.datastructures.graphs;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * <h2>Topological Order</h2>
 * <p>
 * Orders the nodes of a directed graph so that every edge goes forwards: <code>graph[u]</code> has the
 * tasks that need <code>u</code> to be done before. It exists only if the graph has no cycles.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + m)</code> for <code>n</code> nodes and <code>m</code> edges.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/trees-and-graphs/topological-order">Lesson at learnalgorithms.dev</a>
 */
public final class TopologicalOrder {
    private static final int NEW = 0, IN_PROGRESS = 1, DONE = 2;

    private TopologicalOrder() { }

    /**
     * Kahn's algorithm: take, again and again, a task that waits for nobody.
     *
     * @param graph adjacency lists
     * @return the nodes in a valid order, or null if there is a cycle
     */
    public static int[] order(int[][] graph) {
        int n = graph.length;
        int[] waitingFor = new int[n];    // how many tasks must go before each one
        for (int[] next : graph)
            for (int v : next) waitingFor[v]++;

        Queue<Integer> ready = new ArrayDeque<>();
        for (int u = 0; u < n; u++)
            if (waitingFor[u] == 0) ready.add(u);

        int[] order = new int[n];
        int done = 0;
        while (!ready.isEmpty()) {
            int u = ready.poll();
            order[done++] = u;
            for (int v : graph[u])
                if (--waitingFor[v] == 0) ready.add(v);    // it was waiting only for u
        }
        return done == n ? order : null;    // some are left: there is a cycle
    }

    /**
     * Depth-first version: each task is placed before the ones that depend on it, which are already placed.
     *
     * @param graph adjacency lists
     * @return the nodes in a valid order, or null if there is a cycle
     */
    public static int[] depthFirstOrder(int[][] graph) {
        int n = graph.length;
        int[] state = new int[n];
        int[] order = new int[n];
        int[] free = {n};    // the order is filled from the end
        for (int u = 0; u < n; u++)
            if (state[u] == NEW && !place(graph, u, state, order, free)) return null;
        return order;
    }

    private static boolean place(int[][] graph, int u, int[] state, int[] order, int[] free) {
        state[u] = IN_PROGRESS;
        for (int v : graph[u]) {
            if (state[v] == IN_PROGRESS) return false;    // back to a node of the current path: a cycle
            if (state[v] == NEW && !place(graph, v, state, order, free)) return false;
        }
        state[u] = DONE;
        order[--free[0]] = u;
        return true;
    }
}
