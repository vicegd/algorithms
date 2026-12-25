package topics.approximation;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Traveling Salesman from the Spanning Tree</h2>
 * <p>
 * Visits the cities in the order of a depth-first search of the minimum spanning tree. At most twice the
 * best tour, if going straight is never longer than a detour.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n^2)</code>.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/randomness-and-approximation/approximation-algorithms#the-traveling-salesman-with-a-tree">Lesson at learnalgorithms.dev</a>
 */
public final class TourFromTree {
    private TourFromTree() { }

    /** The order in which to visit the cities, starting at 0. */
    public static List<Integer> tour(int[][] distance) {
        int n = distance.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int u = 0; u < n; u++) children.add(new ArrayList<>());

        // Prim: the minimum spanning tree
        boolean[] inTree = new boolean[n];
        int[] parent = new int[n];         // the closest city of the tree
        inTree[0] = true;
        for (int i = 1; i < n; i++) {
            int next = -1;
            for (int v = 0; v < n; v++)
                if (!inTree[v] && (next == -1 || distance[v][parent[v]] < distance[next][parent[next]]))
                    next = v;
            inTree[next] = true;
            children.get(parent[next]).add(next);
            for (int v = 0; v < n; v++)
                if (!inTree[v] && distance[v][next] < distance[v][parent[v]]) parent[v] = next;
        }

        List<Integer> order = new ArrayList<>();
        visit(children, 0, order);
        return order;
    }

    // depth-first: each city, before its children
    private static void visit(List<List<Integer>> children, int u, List<Integer> order) {
        order.add(u);
        for (int v : children.get(u)) visit(children, v, order);
    }
}
