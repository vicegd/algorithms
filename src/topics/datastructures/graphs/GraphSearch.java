package topics.datastructures.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * <h2>Breadth-First and Depth-First Search</h2>
 * <p>
 * Explores a graph given by its adjacency lists: <code>graph[u]</code> has the neighbors of node <code>u</code>.
 * Breadth-first search uses a queue, and depth-first search uses recursion.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + m)</code> for <code>n</code> nodes and <code>m</code> edges.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/graphs">Lesson at learnalgorithms.dev</a>
 */
public final class GraphSearch {

    private GraphSearch() { }

    /**
     * Breadth-first search: number of edges of the shortest path to each node.
     *
     * @param graph adjacency lists
     * @param start node where the search starts
     * @return distance to each node, or -1 for the nodes that cannot be reached
     */
    public static int[] distances(int[][] graph, int start) {
        int[] distance = new int[graph.length];
        Arrays.fill(distance, -1);    // -1: not seen yet
        distance[start] = 0;
        Queue<Integer> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            int u = pending.poll();
            for (int v : graph[u])
                if (distance[v] == -1) {
                    distance[v] = distance[u] + 1;
                    pending.add(v);
                }
        }
        return distance;
    }

    /**
     * Depth-first search: nodes in the order in which they are visited.
     *
     * @param graph adjacency lists
     * @param start node where the search starts
     * @return nodes that can be reached, in order of visit
     */
    public static List<Integer> depthFirst(int[][] graph, int start) {
        var order = new ArrayList<Integer>();
        visit(graph, start, new boolean[graph.length], order);
        return order;
    }

    /**
     * Counts the separate pieces of an undirected graph.
     *
     * @param graph adjacency lists, with each edge in both directions
     * @return number of connected components
     */
    public static int countComponents(int[][] graph) {
        boolean[] visited = new boolean[graph.length];
        int components = 0;
        for (int u = 0; u < graph.length; u++)
            if (!visited[u]) {
                components++;
                visit(graph, u, visited, new ArrayList<>());
            }
        return components;
    }

    private static void visit(int[][] graph, int u, boolean[] visited, List<Integer> order) {
        visited[u] = true;
        order.add(u);
        for (int v : graph[u])
            if (!visited[v]) visit(graph, v, visited, order);
    }
}
