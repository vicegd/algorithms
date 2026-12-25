package topics.datastructures.graphs;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of TopologicalOrder</h2>
 *
 * @author vicegd
 */
@DisplayName("Topological Order")
class TopologicalOrderTest {
    // the subjects of the lesson: algorithms, databases, data structures, final project, mathematics, programming
    private static final int[][] SUBJECTS = {{3}, {3}, {0, 1}, {}, {0}, {2}};

    @Test
    @DisplayName("The subjects of the lesson")
    void subjects() {
        assertArrayEquals(new int[] {4, 5, 2, 0, 1, 3}, TopologicalOrder.order(SUBJECTS));
        assertArrayEquals(new int[] {5, 4, 2, 1, 0, 3}, TopologicalOrder.depthFirstOrder(SUBJECTS));
    }

    @Test
    @DisplayName("A cycle has no order")
    void cycle() {
        int[][] cycle = {{1}, {2}, {0}, {0}};
        assertNull(TopologicalOrder.order(cycle));
        assertNull(TopologicalOrder.depthFirstOrder(cycle));
    }

    @Test
    @DisplayName("Empty graph and graph without edges")
    void simple() {
        assertEquals(0, TopologicalOrder.order(new int[0][]).length);
        assertArrayEquals(new int[] {0, 1}, TopologicalOrder.order(new int[2][0]));
        assertArrayEquals(new int[] {1, 0}, TopologicalOrder.depthFirstOrder(new int[2][0]));
    }

    @Test
    @DisplayName("Random graphs: both versions agree on whether there is an order, and it is valid")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 500; round++) {
            int n = 1 + random.nextInt(7);
            int[][] graph = new int[n][];
            for (int u = 0; u < n; u++) {
                int self = u;
                graph[u] = random.ints(0, n).limit(random.nextInt(3)).filter(v -> v != self).distinct().toArray();
            }
            int[] kahn = TopologicalOrder.order(graph);
            int[] depthFirst = TopologicalOrder.depthFirstOrder(graph);
            assertEquals(kahn == null, depthFirst == null);
            if (kahn != null) {
                assertValid(graph, kahn);
                assertValid(graph, depthFirst);
            }
        }
    }

    private static void assertValid(int[][] graph, int[] order) {
        int[] position = new int[order.length];
        for (int i = 0; i < order.length; i++) position[order[i]] = i;
        for (int u = 0; u < graph.length; u++)
            for (int v : graph[u]) assertTrue(position[u] < position[v]);
    }
}
