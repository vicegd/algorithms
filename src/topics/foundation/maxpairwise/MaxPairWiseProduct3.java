package topics.foundation.maxpairwise;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Maximum Pairwise Product (brute force)</h2>
 * <p>
 * Computes the maximum pairwise product of a list of integers read from a text
 * file, using <strong>brute force</strong>: it tries every pair.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N&sup2;)</code> - The two nested loops multiply every element by every other element, so the number of operations grows quadratically with the size of the input.</li>
 * <li><strong>Space Complexity:</strong> <code>O(N)</code> - The whole dataset is stored in a list.</li>
 * </ul>
 *
 * @author vicegd
 */
public class MaxPairWiseProduct3 {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProduct3.class);
    private final List<Integer> numbers = new ArrayList<>();
    
    /**
     * Reads the dataset (one line of integers separated by spaces) from the text file.
     */
    public MaxPairWiseProduct3() {
        Path path = Paths.get("src/topics/foundation/maxpairwise/MaxPairWiseProductRandomNumbers.txt");
        
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = reader.readLine();
            if (line != null) {
                for (String number : line.split(" ")) {
                    numbers.add(Integer.valueOf(number));
                }
            }
        } catch (IOException e) {
            log.error("Could not read the dataset. Check the file path and permissions.", e);
        }
    }
    
    /**
     * Computes the maximum product by trying every pair of different positions.
     * <p>
     * <strong>Note:</strong> one operand is cast to <code>long</code> before multiplying,
     * so the product is computed in 64 bits and does not overflow.
     * </p>
     *
     * @return The maximum pairwise product of the dataset.
     */
    public long compute() {
        long maxProduct = 0;
        
        for (int i = 0; i < numbers.size(); i++) {
            for (int j = 0; j < numbers.size(); j++) {
                // Do not multiply an element by itself
                if (i != j) {
                    // Explicit cast to long prevents 32-bit overflow during multiplication
                    long result = (long) numbers.get(i) * numbers.get(j);
                    
                    if (result > maxProduct) {
                        maxProduct = result;
                    }
                }
            }
        }
        
        log.info("The computed result is = {}", maxProduct);
        return maxProduct;
    }
}