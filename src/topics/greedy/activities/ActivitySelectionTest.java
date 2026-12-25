package topics.greedy.activities;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of ActivitySelection</h2>
 *
 * @author vicegd
 */
@DisplayName("Activity Selection")
class ActivitySelectionTest {

    @Test
    @DisplayName("The requests of the lesson")
    void lesson() {
        int[][] requests = {{8, 11}, {9, 10}, {10, 12}, {11, 14}, {12, 13}, {13, 16}, {15, 17}, {16, 18}};
        int[][] expected = {{9, 10}, {10, 12}, {12, 13}, {13, 16}, {16, 18}};
        assertArrayEquals(expected, ActivitySelection.selectActivities(requests).toArray(new int[0][]));
        assertEquals(0, ActivitySelection.selectActivities(new int[0][]).size());
    }

    @Test
    @DisplayName("Always optimal: against every subset")
    void againstBruteForce() {
        var random = new Random(1);
        for (int round = 0; round < 500; round++) {
            int[][] a = new int[random.nextInt(9)][];
            for (int i = 0; i < a.length; i++) {
                int start = random.nextInt(12);
                a[i] = new int[] {start, start + 1 + random.nextInt(5)};
            }
            assertEquals(bruteForce(a), ActivitySelection.selectActivities(a).size());
        }
    }

    private static int bruteForce(int[][] a) {
        int best = 0;
        for (int mask = 0; mask < 1 << a.length; mask++) {
            boolean compatible = true;
            for (int i = 0; i < a.length; i++)
                for (int j = i + 1; j < a.length; j++)
                    if ((mask >> i & 1) == 1 && (mask >> j & 1) == 1 && a[i][0] < a[j][1] && a[j][0] < a[i][1])
                        compatible = false;
            if (compatible) best = Math.max(best, Integer.bitCount(mask));
        }
        return best;
    }
}
