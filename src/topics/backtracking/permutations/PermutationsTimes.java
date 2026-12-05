package topics.backtracking.permutations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Empirical Runtime Analysis for Permutations</h2>
 * <p>
 * Measures the time needed to generate all the permutations of <i>n</i> elements
 * with backtracking, for increasing values of <i>n</i>. The time grows as
 * <code>O(n!)</code>, so it soon becomes intractable: stop the program when the
 * times get too long.
 * </p>
 *
 * @author vicegd
 */
public class PermutationsTimes {
    private static final Logger log = LoggerFactory.getLogger(PermutationsTimes.class);

    private static int n;
    private static int[] v;
    private static int[] sol;
    private static boolean[] mark;
    private static long counter;

    /**
     * Generates the permutations for n = 1, 2, 3... and logs the time of each size.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        for (int dim = 1; dim <= 30; dim++) {
            counter = 0;
            n = dim;
            v = new int[n];
            for (int i = 0; i < n; i++) {
                v[i] = i;
            }
            mark = new boolean[n];
            sol = new int[n];

            long t1 = System.currentTimeMillis();
            backtracking(0);
            long t2 = System.currentTimeMillis();
            log.info("n = {} | permutations = {} | time = {} ms", n, counter, t2 - t1);
        }
    }

    /**
     * Places an element at position {@code level} of the permutation and
     * continues with the next position.
     *
     * @param level The position of the permutation being filled.
     */
    private static void backtracking(int level) {
        if (level == n) { // A complete permutation has been built
            counter++;
        } else {
            for (int j = 0; j < n; j++) {
                if (!mark[j]) {
                    sol[level] = v[j];
                    mark[j] = true;
                    backtracking(level + 1);
                    mark[j] = false;
                }
            }
        }
    }
}
