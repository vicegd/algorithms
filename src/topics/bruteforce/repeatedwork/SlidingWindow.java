package topics.bruteforce.repeatedwork;

import java.util.HashMap;
import java.util.Map;

/**
 * <h2>Sliding Window</h2>
 * <p>
 * Moves a range over the data and updates its result with what enters and what leaves,
 * instead of calculating it again.
 * </p>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/brute-force/avoiding-repeated-work">Lesson at learnalgorithms.dev</a>
 */
public final class SlidingWindow {

    private SlidingWindow() { }

    /**
     * Largest sum of k consecutive elements, in O(n).
     *
     * @param a array of integers
     * @param k size of the window, from 1 to a.length
     * @return the largest sum
     */
    public static long bestWindow(int[] a, int k) {
        if (k < 1 || k > a.length) throw new IllegalArgumentException("k must be between 1 and " + a.length);
        long sum = 0;
        for (int i = 0; i < k; i++) sum += a[i];
        long best = sum;
        for (int i = k; i < a.length; i++) {
            sum += a[i] - a[i - k];    // one enters, one leaves
            best = Math.max(best, sum);
        }
        return best;
    }

    /**
     * Length of the longest run of consecutive characters without repetitions, in O(n) on average.
     *
     * @param text any text
     * @return length of the longest run
     */
    public static int longestWithoutRepeats(String text) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0, best = 0;
        for (int end = 0; end < text.length(); end++) {
            char c = text.charAt(end);
            if (lastSeen.getOrDefault(c, -1) >= start)
                start = lastSeen.get(c) + 1;    // leave the repeated one behind
            lastSeen.put(c, end);
            best = Math.max(best, end - start + 1);
        }
        return best;
    }
}
