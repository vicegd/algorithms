package topics.divideconquer.maxsum;

/**
 * <h2>Maximum Subarray Sum</h2>
 * <p>
 * Finds the contiguous subsequence with the largest sum. The class goes from a
 * cubic brute-force approach to an <code>O(N log N)</code> Divide &amp; Conquer approach,
 * and to a single pass in <code>O(N)</code> (Kadane's algorithm).
 * </p>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/divide-and-conquer/maximum-subarray">Lesson at learnalgorithms.dev</a>
 */
public class MaxSum {

    /**
     * <h4>1. Naive Cubic Approach O(N&sup3;)</h4>
     * <p>
     * Tests every possible combination of start and end indices (i and j), 
     * and uses a third nested loop (k) to calculate the sum from scratch every time.
     * </p>
     *
     * @param v Array of integers.
     * @return The maximum contiguous sum.
     */
    public int maxSubarrayCubic(int[] v) {
        if (v == null || v.length == 0) return 0;
        
        int max = Integer.MIN_VALUE; // Protects against all-negative arrays
        int n = v.length;
        
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;
                // Recomputes the sum from scratch (this is what makes it cubic)
                for (int k = i; k <= j; k++) {
                    sum += v[k];
                }
                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    } 

    /**
     * <h4>2. Optimized Quadratic Approach O(N&sup2;)</h4>
     * <p>
     * Eliminates the third loop. It recognizes that the sum of array[i..j] 
     * is the sum of array[i..j-1] plus array[j], so it keeps a running sum.
     * </p>
     *
     * @param v Array of integers.
     * @return The maximum contiguous sum.
     */
    public int maxSubarrayQuadratic(int[] v) {
        if (v == null || v.length == 0) return 0;
        
        int max = Integer.MIN_VALUE;
        int n = v.length;
        
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += v[j]; // Running sum
                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    } 

    /**
     * <h4>3. Divide &amp; Conquer Approach O(N log N)</h4>
     * <p>
     * Divides the array into two halves recursively. The maximum subarray must lie:
     * 1. Entirely in the left half.
     * 2. Entirely in the right half.
     * 3. Crossing the midpoint.
     * </p>
     *
     * @param v Array of integers.
     * @return The maximum contiguous sum.
     */
    public int maxSubarrayDivideAndConquer(int[] v) {
        if (v == null || v.length == 0) return 0;
        return maxSumByDivision(0, v.length - 1, v);
    }

    private int maxSumByDivision(int left, int right, int[] v) {  
        if (left == right) {
            return v[left]; // Base case: 1 element
        }

        // (left + right) / 2 could overflow for very large indices
        int center = left + (right - left) / 2;
        
        int maxLeft = maxSumByDivision(left, center, v);
        int maxRight = maxSumByDivision(center + 1, right, v);  

        // CROSSING SUM CALCULATION
        // Scan leftward from the center
        int sum1 = 0;
        int maxSum1 = Integer.MIN_VALUE;
        for (int i = center; i >= left; i--) {
            sum1 += v[i];
            if (sum1 > maxSum1) maxSum1 = sum1;
        }

        // Scan rightward from the center
        int sum2 = 0;
        int maxSum2 = Integer.MIN_VALUE;
        for (int i = center + 1; i <= right; i++) {
            sum2 += v[i];
            if (sum2 > maxSum2) maxSum2 = sum2;
        }

        return biggest(maxLeft, maxRight, maxSum1 + maxSum2);
    }

    /**
     * Helper to return the largest of three numbers.
     */
    private int biggest(int a, int b, int c) { 
        return Math.max(a, Math.max(b, c));
    }

    /**
     * <h4>4. Kadane's Algorithm O(N)</h4>
     * <p>
     * The best subarray that ends at each position either extends the best one that
     * ends at the previous position, or starts again here.
     * </p>
     *
     * @param v Array of integers.
     * @return The maximum contiguous sum.
     */
    public int maxSubarrayLinear(int[] v) {
        if (v == null || v.length == 0) return 0;

        int endingHere = v[0];
        int best = v[0];
        for (int i = 1; i < v.length; i++) {
            endingHere = Math.max(v[i], endingHere + v[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }
}
