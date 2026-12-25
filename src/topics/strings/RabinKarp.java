package topics.strings;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Rabin-Karp</h2>
 * <p>
 * Looks for a pattern in a text comparing a hash that is updated when the window moves. If the hashes are
 * equal, checks the letters.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + m)</code> on average, and <code>O(n * m)</code> in the worst case.</li>
 * <li>Space: <code>O(1)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/searching-in-text#rabinkarp-comparing-numbers">Lesson at learnalgorithms.dev</a>
 */
public final class RabinKarp {
    private RabinKarp() { }

    /** All the positions at which the pattern appears (letters with codes below 256). */
    public static List<Integer> search(String text, String pattern) {
        final long BASE = 256, PRIME = 1_000_003;
        int n = text.length(), m = pattern.length();
        List<Integer> found = new ArrayList<>();
        if (m > n) return found;

        long highest = 1;    // the value of the first digit: BASE^(m - 1)
        for (int i = 1; i < m; i++) highest = highest * BASE % PRIME;
        long wanted = 0, window = 0;
        for (int i = 0; i < m; i++) {
            wanted = (wanted * BASE + pattern.charAt(i)) % PRIME;
            window = (window * BASE + text.charAt(i)) % PRIME;
        }

        for (int start = 0; ; start++) {
            // the same number: check the letters, in case it is a coincidence
            if (window == wanted && text.startsWith(pattern, start)) found.add(start);
            if (start + m == n) return found;
            window = (window - text.charAt(start) * highest % PRIME + PRIME) % PRIME;    // one leaves
            window = (window * BASE + text.charAt(start + m)) % PRIME;                   // another enters
        }
    }
}
