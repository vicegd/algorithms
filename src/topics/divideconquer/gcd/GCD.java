package topics.divideconquer.gcd;

/**
 * <h2>Greatest Common Divisor</h2>
 * <p>
 * Compares a naive search for the greatest common divisor with Euclid's
 * algorithm, a Divide &amp; Conquer approach that is much faster.
 * </p>
 *
 * @author vicegd
 */
public class GCD {

    /**
     * <h4>Naive Algorithm</h4>
     * <p>
     * Tries every integer from 1 up to the smaller of the two numbers and keeps
     * the largest one that divides both.
     * </p>
     * <ul>
     * <li><strong>Time Complexity:</strong> <code>O(min(a, b))</code></li>
     * <li><strong>Space Complexity:</strong> <code>O(1)</code></li>
     * </ul>
     *
     * @param a First number
     * @param b Second number
     * @return The Greatest Common Divisor
     */
    public long naiveGCD(long a, long b) {
        // Work with absolute values so that negative inputs are also valid
        a = Math.abs(a);
        b = Math.abs(b);
        
        if (a == 0) return b;
        if (b == 0) return a;

        long gcd = 1;
        long limit = Math.min(a, b);
        
        for (long d = 1; d <= limit; d++) {
            if ((a % d == 0) && (b % d == 0)) {
                gcd = d;
            }
        }
        return gcd;
    }

    /**
     * <h4>Euclidean Algorithm</h4>
     * <p>
     * A recursive Divide and Conquer approach. It relies on the property 
     * that gcd(a, b) = gcd(b, a mod b), because any common divisor of a and b also
     * divides the remainder a mod b.
     * </p>
     * <ul>
     * <li><strong>Time Complexity:</strong> <code>O(log(min(a, b)))</code> - Linear in the number of digits, while the naive version is linear in the value.</li>
     * <li><strong>Space Complexity:</strong> <code>O(log(min(a, b)))</code> - Call stack depth.</li>
     * </ul>
     *
     * @param a First number
     * @param b Second number
     * @return The Greatest Common Divisor
     */
    public long euclideanGCD(long a, long b) {
        // Work with absolute values
        a = Math.abs(a);
        b = Math.abs(b);
        
        return euclideanHelper(a, b);
    }

    /**
     * Tail-recursive helper; it assumes non-negative inputs.
     */
    private long euclideanHelper(long a, long b) {
        if (b == 0) {
            return a;
        }
        // Divide: the problem is reduced to (b, a mod b).
        // Conquer: solve it recursively.
        long remainder = a % b;
        return euclideanHelper(b, remainder);
    }
}