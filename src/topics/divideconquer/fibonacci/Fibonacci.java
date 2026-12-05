package topics.divideconquer.fibonacci;

/**
 * <h2>Fibonacci Sequence</h2>
 * <p>
 * Computes the N-th Fibonacci number in several ways, to show how the same
 * problem can have very different costs, from exponential to logarithmic.
 * </p>
 *
 * @author vicegd
 * @see topics.dynamic.fibonacci.Fibonacci for Dynamic Programming approaches.
 */
public class Fibonacci {

    /**
     * <h4>1. Iterative Approach (Linear)</h4>
     * <p>Standard baseline approach for comparison.</p>
     * <ul>
     * <li><strong>Time:</strong> O(N)</li>
     * <li><strong>Space:</strong> O(1)</li>
     * </ul>
     */
    public long fibonacciIterative(int n) {
        if (n < 0) throw new IllegalArgumentException("Fibonacci undefined for negative numbers.");
        if (n == 0) return 0;

        long n1 = 0;
        long n2 = 1;
        for (int i = 2; i <= n; i++) {
            long sum = n1 + n2;
            n1 = n2;
            n2 = sum;
        }
        return n2;
    }

    /**
     * <h4>2. Array-Based Approach (Memoization)</h4>
     * <p>Stores all intermediate results. (Primarily a Dynamic Programming concept).</p>
     * <ul>
     * <li><strong>Time:</strong> O(N)</li>
     * <li><strong>Space:</strong> O(N)</li>
     * </ul>
     */
    public long fibonacciArray(int n) {
        if (n < 0) throw new IllegalArgumentException("Fibonacci undefined for negative numbers.");
        if (n == 0) return 0;
        if (n == 1) return 1;

        long[] v = new long[n + 1];
        v[0] = 0;
        v[1] = 1;
        for (int i = 2; i <= n; i++) {
            v[i] = v[i - 1] + v[i - 2];
        }
        return v[n];
    }

    /**
     * <h4>3. Tail Recursive (D&amp;C by Subtraction)</h4>
     * <p>A linear recursive version. It divides the problem by subtracting 1 
     * at each step, passing the accumulated state forward.</p>
     * <ul>
     * <li><strong>Time:</strong> O(N)</li>
     * <li><strong>Space:</strong> O(N) (Call stack)</li>
     * </ul>
     */
    public long fibonacciTailRecursive(int n) {
        if (n < 0) throw new IllegalArgumentException("Fibonacci undefined for negative numbers.");
        return tailHelper(0, 1, n);
    }

    private long tailHelper(long n1, long n2, int n) {
        if (n == 0) return n1;
        if (n == 1) return n2;
        return tailHelper(n2, n1 + n2, n - 1);
    }

    /**
     * <h4>4. Naive Recursive (The Overlapping Trap)</h4>
     * <p>Direct translation of F(n) = F(n-1) + F(n-2). It is the classic example of
     * Divide and Conquer going wrong: the subproblems overlap, so the same values
     * are computed again and again.</p>
     * <ul>
     * <li><strong>Time:</strong> O(&phi;<sup>N</sup>), exponential, with &phi; = (1 + &radic;5) / 2 &asymp; 1.618</li>
     * <li><strong>Space:</strong> O(N) (Call stack)</li>
     * </ul>
     */
    public long fibonacciNaiveRecursive(int n) {
        if (n < 0) throw new IllegalArgumentException("Fibonacci undefined for negative numbers.");
        if (n <= 1) return n;
        return fibonacciNaiveRecursive(n - 1) + fibonacciNaiveRecursive(n - 2);
    }

    /**
     * <h4>5. Logarithmic Approach (D&amp;C by Division)</h4>
     * <p>D&amp;C algorithm based on raising the Fibonacci matrix [[1, 1], [1, 0]] to the
     * N-th power by repeated squaring. It halves the exponent at each step instead
     * of subtracting 1.</p>
     * <ul>
     * <li><strong>Time:</strong> O(log N)</li>
     * <li><strong>Space:</strong> O(1)</li>
     * </ul>
     */
    public long fibonacciLogarithmic(int n) {
        if (n < 0) throw new IllegalArgumentException("Fibonacci undefined for negative numbers.");
        if (n == 0) return 0;
        
        long i = 1, j = 0, k = 0, h = 1, t;
        while (n > 0) {
            if (n % 2 == 1) {
                t = j * h;
                j = i * h + j * k + t;
                i = i * k + t;
            }
            t = h * h;
            h = 2 * k * h + t;
            k = k * k + t;
            n = n / 2;
        }
        return j;
    }
}