package topics.sorting.quicksort;

import org.junit.jupiter.api.Test;

import topics.sorting.utils.SortingAlgorithm;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTimeout;

/**
 * Tests of Quicksort with a three-way partition, above all with repeated elements.
 *
 * @author vicegd
 */
class QuicksortThreeWayTest {
    private final SortingAlgorithm sorting = new QuicksortThreeWay();

    private void check(int[] elements) {
        int[] expected = elements.clone();
        Arrays.sort(expected);
        sorting.sort(elements);
        assertArrayEquals(expected, elements);
    }

    @Test
    void shouldSortRandomArraysWithAndWithoutRepetitions() {
        Random random = new Random(1);
        for (int values : new int[] {1, 2, 3, 10, 1_000_000}) {
            for (int size = 0; size < 200; size++) {
                check(random.ints(size, 0, values).toArray());
            }
        }
    }

    @Test
    void shouldHandleNull() {
        assertDoesNotThrow(() -> sorting.sort(null));
    }

    /** With the usual partition, this case ends with a StackOverflowError. */
    @Test
    void shouldSortAMillionEqualElementsInLinearTime() {
        int[] equal = new int[1_000_000];
        Arrays.fill(equal, 7);
        assertTimeout(Duration.ofSeconds(5), () -> check(equal));
    }
}
