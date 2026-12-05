package topics.foundation.maxpairwise;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Maximum Pairwise Product (sorting first)</h2>
 * <p>
 * Computes the maximum pairwise product of a list of integers read from a text
 * file. It improves on the <code>O(N&sup2;)</code> brute-force version by sorting
 * the list first, so the two largest values end up in the first two positions.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N log N)</code> - The cost is dominated by the sort (TimSort in Java), so the algorithm is no longer quadratic and handles large datasets.</li>
 * <li><strong>Space Complexity:</strong> <code>O(N)</code> - The whole dataset is stored in a list.</li>
 * </ul>
 *
 * @author vicegd
 */
public class MaxPairWiseProduct4 {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProduct4.class);
    private final List<Integer> numbers = new ArrayList<>();
    
    /**
     * Reads the dataset (one line of integers separated by spaces) from the text file.
     */
    public MaxPairWiseProduct4() {
        Path path = Paths.get("src/topics/foundation/maxpairwise/MaxPairWiseProductRandomNumbers.txt");
        
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = reader.readLine();
            if (line != null) {
                for (String number : line.split(" ")) {
                    numbers.add(Integer.valueOf(number));
                }
            }
        } catch (IOException e) {
            log.error("Could not read the dataset.", e);
        }
    }
    
    /**
     * Computes the maximum product by sorting the list in descending order and
     * multiplying the first two elements.
     * <p>
     * <i>Note: this assumes that the largest product comes from the two largest
     * values, which is true when the numbers are not negative.</i>
     * </p>
     *
     * @return The maximum pairwise product of the dataset.
     * @throws IllegalStateException if the dataset contains fewer than two elements.
     */
    public long compute() {
        if (numbers.size() < 2) {
            throw new IllegalStateException("The dataset must contain at least two numbers.");
        }

        // Sort descending to place the largest integers at indices 0 and 1
        numbers.sort(Collections.reverseOrder());
        
        // Store them as long so that the product is computed in 64 bits
        long candidate1 = numbers.get(0);
        long candidate2 = numbers.get(1);

        long maxProduct = candidate1 * candidate2;
        
        log.info("The computed result is = {}", maxProduct);
        return maxProduct;
    }
}