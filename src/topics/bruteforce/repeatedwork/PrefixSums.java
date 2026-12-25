package topics.bruteforce.repeatedwork;

/**
 * <h2>Prefix Sums</h2>
 * <p>
 * Prepares an array once, in linear time, to answer in constant time how much any range adds up to.
 * </p>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/brute-force/avoiding-repeated-work">Lesson at learnalgorithms.dev</a>
 */
public final class PrefixSums {

    private PrefixSums() { }

    /**
     * @param a array of integers
     * @return array of n + 1 positions, in which position i has the sum of the first i elements
     */
    public static long[] prefixSums(int[] a) {
        long[] prefix = new long[a.length + 1];
        for (int i = 0; i < a.length; i++)
            prefix[i + 1] = prefix[i] + a[i];
        return prefix;
    }

    /**
     * @param prefix result of {@link #prefixSums(int[])}
     * @param from   first position of the range
     * @param to     last position of the range (included)
     * @return sum of the range
     */
    public static long rangeSum(long[] prefix, int from, int to) {
        return prefix[to + 1] - prefix[from];
    }
}
