package topics.datastructures.graphs;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of MaximumFlow</h2>
 *
 * @author vicegd
 */
@DisplayName("Maximum Flow")
class MaximumFlowTest {
    @Test
    @DisplayName("The network of the lesson, and the small one that needs to undo")
    void lesson() {
        assertEquals(18, MaximumFlow.maximumFlow(new int[][] {{0, 10, 9, 0, 0, 0}, {0, 0, 0, 6, 4, 0}, {0, 0, 0, 0, 9, 0},
            {0, 0, 0, 0, 0, 8}, {0, 0, 0, 5, 0, 10}, {0, 0, 0, 0, 0, 0}}, 0, 5));
        assertEquals(2, MaximumFlow.maximumFlow(new int[][] {{0, 1, 1, 0}, {0, 0, 1, 1}, {0, 0, 0, 1}, {0, 0, 0, 0}}, 0, 3));
    }

    @Test
    @DisplayName("Random networks: the flow is equal to the minimum cut")
    void minimumCut() {
        var random = new Random(1);
        for (int round = 0; round < 300; round++) {
            int n = 2 + random.nextInt(5);
            int[][] capacity = new int[n][n];
            for (int u = 0; u < n; u++)
                for (int v = 0; v < n; v++)
                    if (u != v && random.nextInt(3) > 0) capacity[u][v] = random.nextInt(10);
            int minimum = Integer.MAX_VALUE;
            for (int side = 1; side < 1 << n; side += 2) {    // the groups with the source, 0
                if ((side >> n - 1 & 1) == 1) continue;       // and without the sink
                int cut = 0;
                for (int u = 0; u < n; u++)
                    for (int v = 0; v < n; v++)
                        if ((side >> u & 1) == 1 && (side >> v & 1) == 0) cut += capacity[u][v];
                minimum = Math.min(minimum, cut);
            }
            assertEquals(minimum, MaximumFlow.maximumFlow(capacity, 0, n - 1));
        }
    }
}
