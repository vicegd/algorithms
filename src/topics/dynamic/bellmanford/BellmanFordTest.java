package topics.dynamic.bellmanford;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of BellmanFord</h2>
 *
 * @author vicegd
 */
@DisplayName("Bellman-Ford Algorithm")
class BellmanFordTest {

    @Test
    @DisplayName("Negative weights")
    void negativeWeights() {
        int[][] edges = {{3, 4, 1}, {1, 3, 2}, {2, 1, -3}, {0, 1, 4}, {0, 2, 5}};
        assertArrayEquals(new int[] {0, 2, 5, 4, 5}, BellmanFord.distances(5, edges, 0).orElseThrow());
    }

    @Test
    @DisplayName("Negative cycle")
    void negativeCycle() {
        int[][] edges = {{0, 1, 3}, {1, 2, 4}, {2, 3, -6}, {3, 1, 1}, {2, 4, 2}};
        assertTrue(BellmanFord.distances(5, edges, 0).isEmpty());
    }

    @Test
    @DisplayName("Nodes that cannot be reached, even with a negative cycle there")
    void unreachable() {
        int[][] edges = {{0, 1, 3}, {2, 3, -1}, {3, 2, -1}};
        assertArrayEquals(new int[] {0, 3, BellmanFord.INF, BellmanFord.INF}, BellmanFord.distances(4, edges, 0).orElseThrow());
    }
}
