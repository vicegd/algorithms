package topics.bruteforce.repeatedwork;

/**
 * <h2>Two Pointers</h2>
 * <p>
 * Finds two elements of a <b>sorted</b> array that add up to a target, in <code>O(n)</code>
 * instead of the <code>O(n&sup2;)</code> of trying every pair.
 * </p>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/brute-force/avoiding-repeated-work">Lesson at learnalgorithms.dev</a>
 */
public final class TwoPointers {

    private TwoPointers() { }

    /**
     * Brute force: every pair.
     *
     * @param a      array of integers
     * @param target sum to find
     * @return positions of the two elements, or null if there are none
     */
    public static int[] pairBruteForce(int[] a, int target) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if ((long) a[i] + a[j] == target) return new int[] {i, j};
        return null;
    }

    /**
     * One position from each end.
     *
     * @param sorted array in increasing order
     * @param target sum to find
     * @return positions of the two elements, or null if there are none
     */
    public static int[] pairWithSum(int[] sorted, int target) {
        int low = 0, high = sorted.length - 1;
        while (low < high) {
            long sum = (long) sorted[low] + sorted[high];
            if (sum == target) return new int[] {low, high};
            if (sum < target) low++;    // sorted[low] is too small for all the others
            else high--;                // sorted[high] is too large for all the others
        }
        return null;
    }
}
