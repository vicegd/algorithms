package topics.foundation.search;

import java.util.List;

/**
 * <h2>Searching</h2>
 * <p>
 * Three ways of searching for a value: sequential search, sequential search
 * with a sentinel, and binary search, to compare how they work and what they cost.
 * </p>
 *
 * @author vicegd
 */
public class Search {

    /**
     * Performs a standard sequential (linear) search across an array.
     * <p>
     * <strong>Complexity:</strong> <code>O(N)</code> Time | <code>O(1)</code> Space.
     * Checks the elements one by one until it finds the value or reaches the end.
     * </p>
     *
     * @param list  The array of integers to be searched.
     * @param value The value to find.
     * @return <code>true</code> if the value is in the array, <code>false</code> otherwise.
     */
    public boolean searchSequential(int[] list, int value) {
        for (int current : list) {
            if (current == value) {
                return true;
            }
        }
        return false;
    }
  
    /**
     * Performs a sequential search with a sentinel.
     * <p>
     * <strong>How it works:</strong> the value is temporarily added at the end of the
     * list, so the search always finds it. The loop therefore does not need to check
     * the bound <code>(i &lt; length)</code>, which saves one comparison per step.
     * </p>
     * <p>
     * <strong>Complexity:</strong> <code>O(N)</code> Time | <code>O(1)</code> Amortized Space.
     * </p>
     *
     * @param list  The list of integers (it must allow adding an element).
     * @param value The value to find.
     * @return <code>true</code> if the element existed before the sentinel was added.
     */
    public boolean searchSequentialSentinel(List<Integer> list, int value) {
        // Insert the sentinel value to guarantee a match
        list.add(value); 
        
        int index = 0;
        // No bound check is needed: the sentinel stops the loop
        while (list.get(index) != value) {
            index++;
        }
        
        // Found before the last position means it was in the original data
        boolean wasFoundInOriginalData = (index < list.size() - 1);
        
        // Remove the sentinel so the list is left as it was
        list.remove(list.size() - 1);
        
        return wasFoundInOriginalData;
    }
  
    /**
     * Performs a binary search on a sorted array.
     * <p>
     * <strong>How it works:</strong> each iteration compares the value with the middle
     * element and discards half of the remaining elements. <i>The array must be sorted.</i>
     * </p>
     * <p>
     * <strong>Complexity:</strong> <code>O(log N)</code> Time | <code>O(1)</code> Space.
     * </p>
     *
     * @param list  The sorted array of integers.
     * @param value The value to find.
     * @return <code>true</code> if the value is found, <code>false</code> otherwise.
     */
    public boolean searchBinary(int[] list, int value) {
        int left = 0;
        int right = list.length - 1;
        
        while (left <= right) {
            // Computed this way, the midpoint cannot overflow even for huge arrays
            int mid = left + (right - left) / 2;
            
            if (list[mid] == value) {
                return true;
            } else if (list[mid] < value) {
                left = mid + 1; // Discard the left half
            } else {
                right = mid - 1; // Discard the right half
            }
        }
        
        return false;
    }
}