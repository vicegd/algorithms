package topics.largedata;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of BloomFilter</h2>
 *
 * @author vicegd
 */
@DisplayName("Bloom Filter")
class BloomFilterTest {
    @Test
    @DisplayName("It never forgets, and with 10 bits per element there are about 1% of false positives")
    void errors() {
        var filter = new BloomFilter(100_000, 7);
        for (int i = 0; i < 10_000; i++) filter.add("user" + i);
        int wrong = 0;
        for (int i = 0; i < 10_000; i++) {
            assertTrue(filter.mayContain("user" + i));
            if (filter.mayContain("other" + i)) wrong++;
        }
        assertTrue(wrong < 200);
    }
}
