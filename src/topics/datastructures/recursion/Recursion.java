package topics.datastructures.recursion;

/**
 * <h2>First Steps in Recursion</h2>
 * <p>
 * Three small recursive methods: one call (factorial), work before and after the call
 * (countdown), and two calls, which form a tree (climbing stairs).
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><code>factorial</code> and <code>countdown</code>: <code>O(n)</code> time and stack.</li>
 * <li><code>climbStairs</code>: exponential time (the same subproblems are repeated), <code>O(n)</code> stack.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/recursion">Lesson at learnalgorithms.dev</a>
 */
public final class Recursion {

    private Recursion() { }

    /**
     * Computes the factorial of a number.
     *
     * @param n number between 0 and 20 (21! does not fit in a <code>long</code>)
     * @return n!
     * @throws IllegalArgumentException if n is out of range
     */
    public static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("n must be between 0 and 20: " + n);
        if (n == 0) return 1;           // base case
        return n * factorial(n - 1);    // a smaller problem
    }

    /**
     * Shows the order in which the calls start and finish.
     *
     * @param n   number of calls
     * @param log receives one line before and one line after each recursive call
     */
    public static void countdown(int n, StringBuilder log) {
        if (n <= 0) return;
        log.append("before ").append(n).append('\n');
        countdown(n - 1, log);
        log.append("after ").append(n).append('\n');
    }

    /**
     * Counts the ways of climbing a staircase with moves of 1 or 2 steps.
     *
     * @param n number of steps
     * @return number of different ways
     */
    public static long climbStairs(int n) {
        if (n <= 1) return 1;    // nothing left to decide
        return climbStairs(n - 1) + climbStairs(n - 2);
    }
}
