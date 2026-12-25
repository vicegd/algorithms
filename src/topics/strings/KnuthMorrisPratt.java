package topics.strings;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Knuth-Morris-Pratt</h2>
 * <p>
 * Looks for a pattern in a text without ever going back. After a mismatch, the longest border of what
 * matched says how far to move.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + m)</code> for a text of length <code>n</code> and a pattern of length <code>m</code>.</li>
 * <li>Space: <code>O(m)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/searching-in-text">Lesson at learnalgorithms.dev</a>
 */
public final class KnuthMorrisPratt {
    private KnuthMorrisPratt() { }

    /** Border[i]: length of the longest border of the first i + 1 letters. */
    public static int[] borders(String pattern) {
        int[] border = new int[pattern.length()];
        int matched = 0;
        for (int i = 1; i < pattern.length(); i++) {
            while (matched > 0 && pattern.charAt(i) != pattern.charAt(matched))
                matched = border[matched - 1];    // try with a shorter border
            if (pattern.charAt(i) == pattern.charAt(matched)) matched++;
            border[i] = matched;
        }
        return border;
    }

    /** All the positions at which the pattern (not empty) appears. */
    public static List<Integer> search(String text, String pattern) {
        int[] border = borders(pattern);
        List<Integer> found = new ArrayList<>();
        int matched = 0;
        for (int i = 0; i < text.length(); i++) {    // i never goes back
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched))
                matched = border[matched - 1];
            if (text.charAt(i) == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) {
                found.add(i - matched + 1);
                matched = border[matched - 1];       // the next one may overlap
            }
        }
        return found;
    }
}
