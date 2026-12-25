package topics.datastructures.graphs;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of GraphSearch</h2>
 *
 * @author vicegd
 */
@DisplayName("Breadth-First and Depth-First Search")
class GraphSearchTest {
    // the graph of the lesson, plus a node with no edges
    private static final int[][] GRAPH = {{1, 2}, {0, 3, 4}, {0, 4, 5}, {1}, {1, 2}, {2}, {}};

    @Test
    @DisplayName("Distances")
    void distances() {
        assertArrayEquals(new int[] {0, 1, 1, 2, 2, 2, -1}, GraphSearch.distances(GRAPH, 0));
        assertArrayEquals(new int[] {2, 1, 3, 0, 2, 4, -1}, GraphSearch.distances(GRAPH, 3));
    }

    @Test
    @DisplayName("Depth first order")
    void depthFirstOrder() {
        assertEquals(List.of(0, 1, 3, 4, 2, 5), GraphSearch.depthFirst(GRAPH, 0));
    }

    @Test
    @DisplayName("Components")
    void components() {
        assertEquals(2, GraphSearch.countComponents(GRAPH));
        assertEquals(0, GraphSearch.countComponents(new int[0][]));
    }
}
