package topics.randomized;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of Shuffle</h2>
 *
 * @author vicegd
 */
@DisplayName("Fisher-Yates Shuffle")
class ShuffleTest {
    @Test
    @DisplayName("The six orders of three elements come out about the same number of times")
    void fair() {
        var times = new int[322];
        var random = new Random(1);
        for (int i = 0; i < 60_000; i++) {
            int[] a = {1, 2, 3};
            Shuffle.shuffle(a, random);
            times[100 * a[0] + 10 * a[1] + a[2]]++;
        }
        for (int order : new int[] {123, 132, 213, 231, 312, 321}) assertTrue(times[order] > 9_500 && times[order] < 10_500);
    }
}
