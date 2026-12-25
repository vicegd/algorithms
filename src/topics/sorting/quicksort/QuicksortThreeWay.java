package topics.sorting.quicksort;

import topics.sorting.utils.SortingAlgorithm;
import topics.sorting.utils.Util;

/**
 * <h2>Quicksort with a three-way partition</h2>
 * <p>
 * The partition divides the array into elements smaller than, equal to and greater
 * than the pivot, and only the first and the last group are sorted recursively. With
 * many repeated elements it avoids the quadratic cost of {@link Quicksort}.
 * </p>
 *
 * <h3>Complexity Analysis</h3>
 * <ul>
 * <li><strong>Time Complexity (Average):</strong> <code>O(N log N)</code>, and <code>O(N)</code> if all the elements are equal.</li>
 * <li><strong>Time Complexity (Worst):</strong> <code>O(N&sup2;)</code> - if the pivot is repeatedly the maximum or the minimum.</li>
 * <li><strong>Space Complexity:</strong> <code>O(log N)</code> on average for the recursion stack (<code>O(N)</code> in the worst case).</li>
 * <li><strong>Stability:</strong> No.</li>
 * </ul>
 *
 * @author vicegd
 * @see Quicksort
 */
public class QuicksortThreeWay implements SortingAlgorithm {

    @Override
    public void sort(int[] elements) {
        if (elements == null || elements.length <= 1) {
            return;
        }
        quickSortThreeWay(elements, 0, elements.length - 1);
    }

    /**
     * Orders the left, center and right elements, and returns the position of the median.
     */
    private int medianOfThree(int[] elements, int left, int right) {
        int center = left + (right - left) / 2;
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
    private void quickSortThreeWay(int[] elements, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivot = elements[medianOfThree(elements, left, right)];
        // [left, less): smaller; [less, i): equal; [i, greater]: not seen yet
        int less = left;
        int i = left;
        int greater = right;
        while (i <= greater) {
            if (elements[i] < pivot) {
                Util.swap(elements, less++, i++);
            } else if (elements[i] > pivot) {
                Util.swap(elements, i, greater--);
            } else {
                i++;
            }
        }

        // Those equal to the pivot are already in their final position
        quickSortThreeWay(elements, left, less - 1);
        quickSortThreeWay(elements, greater + 1, right);
    }
}
