package topics.sorting.quicksort;

import topics.sorting.utils.SortingAlgorithm;
import topics.sorting.utils.Util;

/**
 * <h2>Quicksort (Median-of-Three)</h2>
 * <p>
 * A divide-and-conquer sorting algorithm. This implementation chooses the pivot
 * with the median-of-three rule, which avoids the worst case on arrays that are
 * already sorted (or sorted in reverse order).
 * </p>
 *
 * <h3>Algorithm Steps</h3>
 * <ol>
 * <li>Select a pivot using the median value among the left, center, and right elements.</li>
 * <li>Partition the array so that elements smaller than the pivot are moved to its left, and larger elements to its right.</li>
 * <li>Recursively apply the same logic to the left and right sub-arrays.</li>
 * <li>Base case: sub-arrays of 3 or fewer elements are already sorted by the median-of-three step.</li>
 * </ol>
 *
 * <h3>Complexity Analysis</h3>
 * <ul>
 * <li><strong>Time Complexity (Average/Best):</strong> <code>O(N log N)</code> - The partition generally halves the array.</li>
 * <li><strong>Time Complexity (Worst):</strong> <code>O(N&sup2;)</code> - Occurs if the pivot is repeatedly the maximum or minimum (unlikely with median-of-three).</li>
 * <li><strong>Space Complexity:</strong> <code>O(log N)</code> on average for the recursion stack (<code>O(N)</code> in the worst case).</li>
 * <li><strong>Stability:</strong> No - Swapping elements across the pivot boundary disrupts the relative order of equal elements.</li>
 * </ul>
 *
 * @author vicegd
 * @see topics.sorting.utils.SortingAlgorithm
 */
public class Quicksort implements SortingAlgorithm {

    @Override
    public void sort(int[] elements) {
        if (elements == null || elements.length <= 1) {
            return;
        }
        
        quickSortRecursive(elements, 0, elements.length - 1);
    }

    /**
     * Determines the median-of-three pivot and partially orders the boundaries.
     *
     * @param elements The array being sorted.
     * @param left     The left boundary index.
     * @param right    The right boundary index.
     * @return The index of the selected median element.
     */
    private int medianOfThree(int[] elements, int left, int right) { 
        int center = left + (right - left) / 2; // Prevents potential integer overflow
        
        // Partially sort the three target elements to guarantee: left <= center <= right
        if (elements[left] > elements[center]) {
            Util.swap(elements, left, center);
        }
        if (elements[left] > elements[right]) {
            Util.swap(elements, left, right);
        }
        if (elements[center] > elements[right]) {
            Util.swap(elements, center, right);
        }
        
        return center;
    }

    /**
     * Sorts the segment <code>[left, right]</code> recursively.
     */
    private void quickSortRecursive(int[] elements, int left, int right) {
        if (left >= right) {
            return; // Base case: Segment is 1 element or invalid
        }

        int center = medianOfThree(elements, left, right);
        
        // If the segment has more than 3 elements, proceed with full partitioning
        if ((right - left) >= 3) { 
            int pivot = elements[center]; 
            
            // Hide the pivot at the right boundary to keep it out of the partition logic
            Util.swap(elements, center, right); 
            
            int i = left;
            int j = right - 1;

            do {         
                while (elements[i] <= pivot && i < right) i++; // Scan from left for larger elements
                while (elements[j] >= pivot && j > left) j--;  // Scan from right for smaller elements
                
                if (i < j) {
                    Util.swap(elements, i, j);
                }
            } while (i < j);   

            // Restore the pivot to its correct and final position
            Util.swap(elements, i, right);
            
            // Sort the two parts recursively
            quickSortRecursive(elements, left, i - 1);
            quickSortRecursive(elements, i + 1, right);
        }
    }
}