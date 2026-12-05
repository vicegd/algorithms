package topics.foundation.maxpairwise;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Random Dataset Generator</h2>
 * <p>
 * Generates the dataset used by the maximum pairwise product examples: it writes
 * 100,000 random integers between 0 and 99, separated by spaces, to a text file.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(N)</code> - It generates and writes <i>N</i> random integers.</li>
 * <li><strong>Space Complexity:</strong> <code>O(1)</code> - A <code>BufferedWriter</code> writes the data to disk in chunks, so the whole text is never held in memory.</li>
 * </ul>
 *
 * @author vicegd
 * @see topics.foundation.maxpairwise.MaxPairWiseProduct3
 */
public class MaxPairWiseProductRandomNumbers {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProductRandomNumbers.class);

    /**
     * Generates the dataset file.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String... args) {
        Path path = Paths.get("src/topics/foundation/maxpairwise/MaxPairWiseProductRandomNumbers.txt");
        Random random = new Random();
        int totalNumbers = 100_000;
        
        log.info("Generating {} random integers...", totalNumbers);

        // try-with-resources closes the file even if an exception occurs
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (int i = 0; i < totalNumbers; i++) {
                writer.write(random.nextInt(100) + " ");
            }
            log.info("Dataset written to: {}", path.toAbsolutePath());
        } catch (IOException e) {
            log.error("Could not write the dataset.", e);
        }
    }
}