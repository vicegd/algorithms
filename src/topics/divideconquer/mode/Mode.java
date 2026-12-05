package topics.divideconquer.mode;

import java.util.Arrays;

/**
 * <h2>Mode Calculation</h2>
 * <p>
 * Finds the statistical mode (the most frequently occurring element) in an array,
 * alongside its frequency. Demonstrates how preprocessing data (sorting) can 
 * optimize a quadratic problem into a linearithmic <code>O(N log N)</code> one.
 * </p>
 *
 * @author vicegd
 */
public class Mode {

    /**
     * <h4>1. Naive Iterative Approach</h4>
     * <p>
     * Checks every single element against every other element to count frequencies.
     * </p>
     * <ul>
     * <li><strong>Time Complexity:</strong> <code>O(N&sup2;)</code> - Quadratic.</li>
     * <li><strong>Space Complexity:</strong> <code>O(1)</code> - Constant.</li>
     * </ul>
     *
     * @param v Array of integers.
     * @return An integer array of size 2 where: 
     * index 0 = Mode Value, index 1 = Number of Repetitions.
     */
    public int[] calculateModeNaive(int[] v) {
        if (v == null || v.length == 0) {
            throw new IllegalArgumentException("Cannot calculate the mode of an empty array.");
        }

        int n = v.length;
        int modeValue = v[0];
        int maxRepetitions = 1;

        for (int i = 0; i < n; i++) {
            int currentCounter = 0;
            // Count occurrences of v[i] in the rest of the array
            for (int j = i; j < n; j++) {
                if (v[j] == v[i]) {
                    currentCounter++;
                }
            }
            // Update global mode if the current element appears more times
            if (currentCounter > maxRepetitions) {
                modeValue = v[i];
                maxRepetitions = currentCounter;
            }
        }
        
        return new int[]{modeValue, maxRepetitions};
    }    

    /**
     * <h4>2. Sorting Approach</h4>
     * <p>
     * Sorts the array (with <code>Arrays.sort</code>) so that equal elements end up together. Once sorted, 
     * finding the mode only requires a single linear pass <code>O(N)</code> counting 
     * contiguous identical values.
     * </p>
     * <ul>
     * <li><strong>Time Complexity:</strong> <code>O(N log N)</code> - Dominated by the sort.</li>
     * <li><strong>Space Complexity:</strong> <code>O(N)</code> - To clone the array and prevent side-effects.</li>
     * </ul>
     *
     * @param v Array of integers.
     * @return An integer array of size 2 where: 
     * index 0 = Mode Value, index 1 = Number of Repetitions.
     */
    public int[] calculateModeSorting(int[] v) {
        if (v == null || v.length == 0) {
            throw new IllegalArgumentException("Cannot calculate the mode of an empty array.");
        }

        // Prevent side-effects: Do not mutate the original user array
        int[] copy = v.clone();
        
        Arrays.sort(copy);
        
        int n = copy.length;
        int modeValue = copy[0];
        int maxRepetitions = 1;
        
        int currentCounter = 1;
        
        // Linear scan O(N) over the sorted array
        for (int i = 1; i < n; i++) {
            if (copy[i] == copy[i - 1]) {
                currentCounter++;
                if (currentCounter > maxRepetitions) {
                    modeValue = copy[i];
                    maxRepetitions = currentCounter;
                }
            } else {
                // Sequence broken, reset counter for the new number
                currentCounter = 1;
            }
        }
        
        return new int[]{modeValue, maxRepetitions};
    }    

    /*
     * Pedagogical Note:
     * public int[] calculateModeAdvancedDC(int[] v)
     * There is a more advanced Divide & Conquer method for computing the mode
     * (see, for example, section 3.11 of the course textbook). The sorting
     * approach is used here because it is simpler and performs well.
     */
}