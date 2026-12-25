package topics.greedy.shortestpaths;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of Dijkstra</h2>
 *
 * @author vicegd
 */
@DisplayName("Dijkstra's Algorithm")
class DijkstraTest {

    // the graph of the lesson (A = 0, B = 1, C = 2, D = 3, E = 4), and a node that cannot be reached
    private static final int[][][] GRAPH = {{{1, 4}, {2, 1}}, {{3, 1}, {4, 6}}, {{1, 2}, {3, 5}}, {{4, 3}}, {}, {}};

    @Test
    @DisplayName("Distances and paths of the lesson")
    void lesson() {
        var paths = new Dijkstra(GRAPH, 0);
        int[] expected = {0, 3, 1, 4, 7, Dijkstra.INF};
        for (int v = 0; v < expected.length; v++)
            assertEquals(expected[v], paths.distanceTo(v));
        assertEquals(List.of(0, 2, 1, 3, 4), paths.pathTo(4));
        assertEquals(List.of(0), paths.pathTo(0));
        assertEquals(List.of(), paths.pathTo(5));
    }

    @Test
    @DisplayName("Negative weights are rejected")
    void negativeWeights() {
        int[][][] graph = {{{1, -1}}, {}};
        assertThrows(IllegalArgumentException.class, () -> new Dijkstra(graph, 0));
    }
}
