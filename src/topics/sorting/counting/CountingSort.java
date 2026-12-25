package topics.sorting.counting;

import topics.sorting.utils.SortingAlgorithm;

/**
 * <h2>Counting Sort</h2>
 * <p>
 * Sorts integers without comparing them: it counts how many times each value appears,
 * and then writes each value as many times as it was counted. The values are taken from
 * the smallest to the largest of the array, so negative numbers are also accepted.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n + k)</code>, where <code>k</code> is the size of the range of values.</li>
 * <li>Space: <code>O(k)</code> for the counters. It is only suitable for small ranges.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/sorting/sorting-without-comparisons">Lesson at learnalgorithms.dev</a>
 */
public class CountingSort implements SortingAlgorithm {

    /** Largest range of values accepted, to avoid using too much memory. */
    public static final int MAX_RANGE = 100_000_000;

    /** Creates the sorting algorithm. */
    public CountingSort() { }

    /**
     * Sorts an array of integers in ascending order.
     *
     * @param elements array to sort
     * @throws IllegalArgumentException if the range of values is too large
     */
    @Override
    public void sort(int[] elements) {
        if (elements == null || elements.length <= 1) return;

        int min = elements[0];
        int max = elements[0];
        for (int x : elements) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        long range = (long) max - min + 1;
        if (range > MAX_RANGE)
            throw new IllegalArgumentException("range of values too large: " + range);

        int[] count = new int[(int) range];
        for (int x : elements)
            count[x - min]++;    // how many times each value appears

        int position = 0;
        for (int i = 0; i < count.length; i++)
            for (int times = count[i]; times > 0; times--)
                elements[position++] = min + i;
    }
}
