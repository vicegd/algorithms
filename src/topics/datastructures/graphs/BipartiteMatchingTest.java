package topics.datastructures.graphs;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of BipartiteMatching</h2>
 *
 * @author vicegd
 */
@DisplayName("Bipartite Matching")
class BipartiteMatchingTest {
    @Test
    @DisplayName("Ben needs Ana to change")
    void lesson() {
        assertArrayEquals(new int[] {1, 0, 2}, BipartiteMatching.assign(new int[][] {{0, 1}, {0}, {1, 2}}, 3));
    }

    @Test
    @DisplayName("Random cases: as many pairs as the maximum flow says")
    void flow() {
        var random = new Random(1);
        for (int round = 0; round < 300; round++) {
            int people = 1 + random.nextInt(5), tasks = 1 + random.nextInt(5), n = people + tasks + 2;
            int[][] knows = new int[people][], capacity = new int[n][n];
            for (int p = 0; p < people; p++) {
                knows[p] = random.ints(random.nextInt(4), 0, tasks).distinct().toArray();
                capacity[0][1 + p] = 1;
                for (int t : knows[p]) capacity[1 + p][1 + people + t] = 1;
            }
            for (int t = 0; t < tasks; t++) capacity[1 + people + t][n - 1] = 1;
            int[] doneBy = BipartiteMatching.assign(knows, tasks);
            assertEquals(MaximumFlow.maximumFlow(capacity, 0, n - 1), Arrays.stream(doneBy).filter(p -> p != -1).count());
            assertEquals(Arrays.stream(doneBy).filter(p -> p != -1).count(), Arrays.stream(doneBy).filter(p -> p != -1).distinct().count());
        }
    }
}
