package topics.dynamic.matrixchain;

/**
 * <h2>Matrix Chain Multiplication</h2>
 * <p>
 * The fewest products needed to multiply several matrices, choosing the best order. The subproblems are
 * intervals, solved from the shortest to the longest.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n^3)</code> for <code>n</code> matrices.</li>
 * <li>Space: <code>O(n^2)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/dynamic-programming/intervals-subsets-and-trees#intervals-multiplying-matrices">Lesson at learnalgorithms.dev</a>
 */
public final class MatrixChain {
    private MatrixChain() { }

    /** Matrix k has size sizes[k] × sizes[k + 1]; the minimum number of products. */
    public static long matrixChain(int[] sizes) {
        int n = sizes.length - 1;    // how many matrices
        long[][] cost = new long[n][n];
        for (int length = 2; length <= n; length++)
            for (int i = 0; i + length <= n; i++) {
                int j = i + length - 1;
                cost[i][j] = Long.MAX_VALUE;
                for (int k = i; k < j; k++)    // the last multiplication: i..k by k+1..j
                    cost[i][j] = Math.min(cost[i][j],
                            cost[i][k] + cost[k + 1][j] + (long) sizes[i] * sizes[k + 1] * sizes[j + 1]);
            }
        return cost[0][n - 1];
    }
}
