package topics.parallel.fibonacci;

/**
 * <h2>Naive Recursive Fibonacci</h2>
 * <p>
 * Computes Fibonacci numbers with the plain recursive approach, deliberately
 * without optimizations such as memoization. It is the sequential baseline for the
 * Fork/Join version ({@link FibonacciTask}). Note that parallelism divides the time
 * by (at most) the number of cores, but it does not change the exponential growth.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> Exponential, <code>O(&phi;<sup>N</sup>)</code> with &phi; &asymp; 1.618 (and therefore <code>O(2<sup>N</sup>)</code>). Every call branches into the subproblems N-1 and N-2, which overlap, so the same values are computed many times.</li>
 * <li><strong>Space Complexity:</strong> <code>O(N)</code> - Linear memory required for the deep recursive stack frames.</li>
 * </ul>
 *
 * @author vicegd
 */
public class FibonacciAlgorithm {  
    private final int targetIndex;
  
    /**
     * Initializes the algorithm with the target sequence index.
     *
     * @param targetIndex The index n of the Fibonacci number to compute.
     */
    public FibonacciAlgorithm(int targetIndex) {
        this.targetIndex = targetIndex;
    }
  
    /**
     * Triggers the recursive calculation.
     *
     * @return The computed Fibonacci sequence value.
     */
    public long solve() {
        return calculateFibonacci(this.targetIndex);
    }

    /**
     * Recursive helper.
     */
    private long calculateFibonacci(int current) {
        if (current <= 1) {
            return current;
        }
        return calculateFibonacci(current - 1) + calculateFibonacci(current - 2);
    }
}