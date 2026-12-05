package topics.divideconquer.search;

/**
 * <h2>Binary Search</h2>
 * <p>
 * A classic Divide and Conquer algorithm used to find the position of a target 
 * value within a <strong>sorted array</strong>. It operates by repeatedly 
 * dividing the search interval in half.
 * </p>
 *
 * <h3>Algorithm Steps</h3>
 * <ol>
 * <li>Compare the target value with the element in the middle of the interval (initially, the whole array).</li>
 * <li>If they are equal, return its index.</li>
 * <li>If the target value is smaller, continue with the lower half.</li>
 * <li>Otherwise, continue with the upper half.</li>
 * <li>Repeat until the value is found or the interval is empty.</li>
 * </ol>
 *
 * <h3>Complexity Analysis</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(log N)</code> in the worst/average case. <code>O(1)</code> in the best case (found at the first midpoint).</li>
 * <li><strong>Space Complexity (Iterative):</strong> <code>O(1)</code> - Requires only a few pointers.</li>
 * <li><strong>Space Complexity (Recursive):</strong> <code>O(log N)</code> - Memory consumed by the call stack depth.</li>
 * </ul>
 *
 * @author vicegd
 */
public class BinarySearch {

    /**
     * Iterative implementation of Binary Search.
     * Preferable to the recursive version due to O(1) space complexity.
     *
     * @param v The array to search in, sorted in ascending order.
     * @param x The target value to locate.
     * @return The index of the target value, or Integer.MIN_VALUE if not found.
     */
    public int binarySearchIterative(int[] v, int x) {
        if (v == null || v.length == 0) return Integer.MIN_VALUE;

        int left = 0;
        int right = v.length - 1;

        while (left <= right) {
            // Mathematically safe midpoint calculation to prevent Integer Overflow
            int center = left + (right - left) / 2;

            if (v[center] == x) {
                return center;
            } else if (v[center] > x) {
                right = center - 1; // The target must be in the left half
            } else {
                left = center + 1;  // The target must be in the right half
            }
        }
        
        return Integer.MIN_VALUE; // Target does not exist in the array
    }

    /**
     * Recursive implementation of Binary Search.
     * Shows the Divide and Conquer scheme clearly, though it incurs 
     * O(log N) auxiliary space penalty due to the call stack.
     *
     * @param v The array to search in, sorted in ascending order.
     * @param x The target value to locate.
     * @return The index of the target value, or Integer.MIN_VALUE if not found.
     */
    public int binarySearchRecursive(int[] v, int x) {
        if (v == null || v.length == 0) return Integer.MIN_VALUE;
        return searchByDivision(0, v.length - 1, v, x);
    }

    /**
     * Private recursive helper method handling the bounds.
     */
    private int searchByDivision(int left, int right, int[] v, int x) {
        if (left > right) {
            return Integer.MIN_VALUE; // Search space exhausted
        }

        int center = left + (right - left) / 2;

        if (v[center] == x) {
            return center;
        } else if (v[center] > x) {
            // The target must be in the left half
            return searchByDivision(left, center - 1, v, x);
        } else {
            // The target must be in the right half
            return searchByDivision(center + 1, right, v, x);
        }
    }
}