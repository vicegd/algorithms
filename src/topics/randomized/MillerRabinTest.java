package topics.randomized;

import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of MillerRabin</h2>
 *
 * @author vicegd
 */
@DisplayName("Miller-Rabin")
class MillerRabinTest {
    @Test
    @DisplayName("The numbers up to 20,000, compared with dividing")
    void small() {
        var random = new Random(1);
        for (int n = 0; n < 20_000; n++) {
            int number = n;
            boolean prime = n > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> number % d == 0);
            assertEquals(prime, MillerRabin.probablyPrime(n, 20, random));
        }
    }

    @Test
    @DisplayName("Large numbers, and one that deceives the simple test")
    void large() {
        var random = new Random(1);
        assertTrue(MillerRabin.probablyPrime(Integer.MAX_VALUE, 20, random));
        assertFalse(MillerRabin.probablyPrime(Integer.MAX_VALUE - 2, 20, random));
        assertFalse(MillerRabin.probablyPrime(561, 20, random));
    }
}
