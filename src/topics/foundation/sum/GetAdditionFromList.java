package topics.foundation.sum;

/**
 * <h2>Array Summation</h2>
 * <p>
 * Computes the sum of all the elements of an integer array.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N)</code> - A single pass that visits each element once.</li>
 * <li><strong>Space Complexity:</strong> <code>O(1)</code> - Only a constant amount of extra memory, whatever the size of the array.</li>
 * </ul>
 *
 * @author vicegd
 */
public class GetAdditionFromList {
    
    /**
     * Returns the sum of the elements of an array.
     *
     * @param numbers The array.
     * @return The sum of all its elements.
     */
    public int sum(int[] numbers) {
        int totalValue = 0;
        
        for (int number : numbers) {
            totalValue += number;
        }
        
        return totalValue;
    }
}