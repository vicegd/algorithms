package topics.datastructures.graphs;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of StrongComponents</h2>
 *
 * @author vicegd
 */
@DisplayName("Strongly Connected Components")
class StrongComponentsTest {
    @Test
    @DisplayName("The graph of the lesson")
    void lesson() {
        assertArrayEquals(new int[] {0, 0, 0, 1, 1, 1, 2, 3},
                StrongComponents.components(new int[][] {{1}, {2, 3}, {0, 6}, {4}, {5}, {3, 7}, {7}, {}}));
    }

    @Test
    @DisplayName("Random graphs: the same component if and only if there is a path in both directions")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 300; round++) {
            int n = 1 + random.nextInt(8);
            int[][] graph = new int[n][];
            boolean[][] path = new boolean[n][n];
            for (int u = 0; u < n; u++) {
                graph[u] = random.ints(random.nextInt(3), 0, n).distinct().toArray();
                path[u][u] = true;
                for (int v : graph[u]) path[u][v] = true;
            }
            for (int k = 0; k < n; k++)
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++) path[i][j] |= path[i][k] && path[k][j];
            int[] component = StrongComponents.components(graph);
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++) {
                    assertEquals(path[i][j] && path[j][i], component[i] == component[j]);
                    if (path[i][j]) assertTrue(component[i] <= component[j]);    // topological order
                }
        }
    }
}
