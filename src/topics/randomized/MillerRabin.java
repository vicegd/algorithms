package topics.randomized;

import java.util.Random;

/**
 * <h2>Miller-Rabin</h2>
 * <p>
 * Says whether a number is prime, looking for witnesses that it is not. "Not prime" is always right;
 * "prime" is wrong with a probability of at most 1 / 4^k.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(k log n)</code> multiplications for <code>k</code> rounds.</li>
 * <li>Space: <code>O(1)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/randomness-and-approximation/randomized-algorithms#millerrabin">Lesson at learnalgorithms.dev</a>
 */
public final class MillerRabin {
    private MillerRabin() { }

    /** Is n prime? "false" is certain; "true", wrong with probability below 1 / 4^rounds. */
    public static boolean probablyPrime(int n, int rounds, Random random) {
        if (n < 4) return n == 2 || n == 3;
        if (n % 2 == 0) return false;
        int d = n - 1;
        while (d % 2 == 0) d /= 2;    // n - 1 = d · 2^s
        for (int i = 0; i < rounds; i++) {
            int a = 2 + random.nextInt(n - 3);    // from 2 to n - 2
            if (isWitness(a, d, n)) return false;
        }
        return true;
    }

    // does a prove that n is not prime?
    private static boolean isWitness(int a, int d, int n) {
        long x = power(a, d, n);
        if (x == 1 || x == n - 1) return false;
        for (long e = d; e < n - 1; e *= 2) {
            if (x == n - 1) return false;    // the next square, 1, is legitimate
            x = x * x % n;
        }
        return true;
    }

    // a^exponent mod n, with few multiplications
    private static long power(long a, int exponent, int n) {
        long result = 1;
        for (; exponent > 0; exponent /= 2) {
            if (exponent % 2 == 1) result = result * a % n;
            a = a * a % n;
        }
        return result;
    }
}
