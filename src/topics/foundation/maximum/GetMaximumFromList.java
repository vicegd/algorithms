package topics.foundation.maximum;

/**
 * <h2>Maximum Value Extraction</h2>
 * <p>
 * Finds the maximum element of an integer array with a single sequential pass.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N)</code> - A single pass over all the elements.</li>
 * <li><strong>Space Complexity:</strong> <code>O(1)</code> - Only a constant amount of extra memory.</li>
 * </ul>
 *
 * @author vicegd
 */
public class GetMaximumFromList {
    
    /**
     * Returns the maximum value of an array.
     *
     * @param numbers The array.
     * @return The largest value in the array.
     * @throws IllegalArgumentException if the provided array is null or empty.
     */
    public int max(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("The array must contain at least one element.");
        }
        
        // Start with the first element (not 0), so the result is also correct
        // when all the elements are negative.
        int maximumValue = numbers[0];
        
        for (int number : numbers) {
            if (number > maximumValue) {
                maximumValue = number;
            }
        }
        
        return maximumValue;
    }
}