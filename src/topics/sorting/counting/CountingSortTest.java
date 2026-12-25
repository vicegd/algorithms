package topics.sorting.counting;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of CountingSort</h2>
 *
 * @author vicegd
 */
@DisplayName("Counting Sort")
class CountingSortTest {

    @Test
    @DisplayName("Repeated values")
    void repeatedValues() {
        int[] elements = {3, 1, 0, 3, 1, 3};
        new CountingSort().sort(elements);
        assertArrayEquals(new int[] {0, 1, 1, 3, 3, 3}, elements);
    }

    @Test
    @DisplayName("Same result as Arrays.sort with random data, also negative")
    void stressTest() {
        var random = new Random(1);
        for (int i = 0; i < 1_000; i++) {
            int[] elements = random.ints(random.nextInt(50), -20, 20).toArray();
            int[] expected = elements.clone();
            Arrays.sort(expected);
            new CountingSort().sort(elements);
            assertArrayEquals(expected, elements);
        }
    }

    @Test
    @DisplayName("A range that is too large is rejected")
    void rangeTooLarge() {
        int[] elements = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertThrows(IllegalArgumentException.class, () -> new CountingSort().sort(elements));
    }
}
