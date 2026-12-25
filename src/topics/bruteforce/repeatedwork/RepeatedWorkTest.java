package topics.bruteforce.repeatedwork;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of prefix sums, two pointers and sliding windows</h2>
 *
 * @author vicegd
 */
@DisplayName("Avoiding Repeated Work")
class RepeatedWorkTest {
    private static final int[] WEEK = {4, 2, 7, 1, 3, 5, 6};

    @Test
    @DisplayName("Prefix sums")
    void prefixSums() {
        long[] prefix = PrefixSums.prefixSums(WEEK);
        assertArrayEquals(new long[] {0, 4, 6, 13, 14, 17, 22, 28}, prefix);
        assertEquals(11, PrefixSums.rangeSum(prefix, 2, 4));
        assertEquals(28, PrefixSums.rangeSum(prefix, 0, 6));
        assertArrayEquals(new long[] {0}, PrefixSums.prefixSums(new int[0]));
    }

    @Test
    @DisplayName("Two pointers")
    void twoPointers() {
        int[] a = {1, 3, 4, 6, 8, 11};
        assertArrayEquals(new int[] {2, 3}, TwoPointers.pairWithSum(a, 10));
        assertNull(TwoPointers.pairWithSum(a, 100));
        assertNull(TwoPointers.pairWithSum(new int[] {5}, 10));
        assertNull(TwoPointers.pairWithSum(new int[] {Integer.MAX_VALUE - 1, Integer.MAX_VALUE}, -3));
    }

    @Test
    @DisplayName("Two pointers against brute force")
    void twoPointersAgainstBruteForce() {
        var random = new Random(1);
        for (int round = 0; round < 1000; round++) {
            int[] a = random.ints(random.nextInt(8), -10, 11).sorted().toArray();
            int target = random.nextInt(-20, 21);
            int[] pair = TwoPointers.pairWithSum(a, target);
            assertEquals(TwoPointers.pairBruteForce(a, target) == null, pair == null);
            if (pair != null) assertEquals(target, a[pair[0]] + a[pair[1]]);
        }
    }

    @Test
    @DisplayName("Fixed window")
    void fixedWindow() {
        assertEquals(14, SlidingWindow.bestWindow(WEEK, 3));
        assertEquals(7, SlidingWindow.bestWindow(WEEK, 1));
        assertEquals(28, SlidingWindow.bestWindow(WEEK, 7));
        assertEquals(-3, SlidingWindow.bestWindow(new int[] {-5, -1, -2}, 2));
        assertThrows(IllegalArgumentException.class, () -> SlidingWindow.bestWindow(WEEK, 8));
    }

    @Test
    @DisplayName("Variable window, against brute force")
    void variableWindow() {
        assertEquals(5, SlidingWindow.longestWithoutRepeats("programming"));
        assertEquals(0, SlidingWindow.longestWithoutRepeats(""));
        assertEquals(1, SlidingWindow.longestWithoutRepeats("aaaa"));
        var random = new Random(1);
        for (int round = 0; round < 500; round++) {
            char[] c = new char[random.nextInt(10)];
            for (int i = 0; i < c.length; i++) c[i] = (char) ('a' + random.nextInt(4));
            int best = 0;
            for (int i = 0; i < c.length; i++)
                for (int j = i + 1; j <= c.length; j++) {
                    char[] part = Arrays.copyOfRange(c, i, j);
                    if (new String(part).chars().distinct().count() == part.length) best = Math.max(best, part.length);
                }
            assertEquals(best, SlidingWindow.longestWithoutRepeats(new String(c)));
        }
    }
}
