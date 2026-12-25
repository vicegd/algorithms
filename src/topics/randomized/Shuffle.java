package topics.randomized;

import java.util.Random;

/**
 * <h2>Fisher-Yates Shuffle</h2>
 * <p>
 * Puts an array in a random order. All the orders have the same probability.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n)</code>.</li>
 * <li>Space: <code>O(1)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/randomness-and-approximation/randomized-algorithms#shuffling-well">Lesson at learnalgorithms.dev</a>
 */
public final class Shuffle {
    private Shuffle() { }

    public static void shuffle(int[] a, Random random) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);    // from 0 to i, both included
            int previous = a[i];
            a[i] = a[j];
            a[j] = previous;
        }
    }
}
