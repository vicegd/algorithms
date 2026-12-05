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
 * <h2>Maximum Pairwise Product (single pass)</h2>
 * <p>
 * Computes the maximum pairwise product of a list of integers read from a text
 * file by finding the two largest values in a single pass, without sorting.
 * This is the best possible order, since every element must be looked at.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N)</code> - A single pass over the dataset finds the two largest elements, which is faster than sorting in <code>O(N log N)</code>.</li>
 * <li><strong>Space Complexity:</strong> <code>O(N)</code> - The whole dataset is stored in a list. <i>(It could be <code>O(1)</code> if the numbers were processed while reading the file, without storing them.)</i></li>
 * </ul>
 *
 * @author vicegd
 */
public class MaxPairWiseProduct6 {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProduct6.class);
    private final List<Integer> numbers = new ArrayList<>();
    
    /**
     * Reads the dataset (one line of integers separated by spaces) from the text file.
     */
    public MaxPairWiseProduct6() {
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
     * Computes the maximum product by keeping the two largest values seen so far.
     * <p>
     * <i>Note: the two maximums start at -1, so this assumes that the numbers are
     * not negative (the dataset contains values from 0 to 99).</i>
     * </p>
     *
     * @return The maximum pairwise product of the dataset.
     * @throws IllegalStateException if the dataset contains fewer than two elements.
     */
    public long compute() {
        if (numbers.size() < 2) {
            throw new IllegalStateException("The dataset must contain at least two numbers.");
        }

        long max1 = -1; // The largest value
        long max2 = -1; // The second largest value

        // A single pass finds the two largest values
        for (int currentNumber : numbers) {
            if (currentNumber > max1) {
                max2 = max1;         // The old maximum becomes the second one
                max1 = currentNumber; // New maximum
            } else if (currentNumber > max2) {
                max2 = currentNumber; // Only update max2
            }
        }

        long maxProduct = max1 * max2;
        
        log.info("The computed result is = {}", maxProduct);
        return maxProduct;
    }
}