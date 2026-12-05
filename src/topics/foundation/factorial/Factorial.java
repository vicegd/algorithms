package topics.foundation.factorial;

/**
 * <h2>Factorial Computation</h2>
 * <p>
 * Computes the factorial of an integer recursively. It provides a safe version
 * that validates its input and an unsafe one that shows what happens when a
 * recursion never reaches its base case.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N)</code> - It makes <i>N</i> recursive calls before reaching the base case.</li>
 * <li><strong>Space Complexity:</strong> <code>O(N)</code> - The recursion uses <i>N</i> stack frames.</li>
 * </ul>
 *
 * @author vicegd
 */
public class Factorial {

    /**
     * Computes the factorial recursively, rejecting negative inputs.
     *
     * @param target The number whose factorial is computed.
     * @return The factorial, or <code>-1</code> if the input is negative.
     */
    public long computeSafe(int target) {
        if (target < 0) {
            return -1;
        }
        if (target == 0) {
            return 1;
        }
        return target * computeSafe(target - 1);
    }

    /**
     * Computes the factorial recursively without validating the input.
     * <p>
     * <strong>Warning:</strong> with a negative integer the recursion never
     * reaches the base case and ends in a {@link StackOverflowError}.
     * </p>
     *
     * @param target The number whose factorial is computed.
     * @return The factorial.
     */
    public long computeUnsafe(int target) {
        if (target == 0) {
            return 1;
        }
        return target * computeUnsafe(target - 1);
    }
}