package topics.datastructures.recursion;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of Recursion</h2>
 *
 * @author vicegd
 */
@DisplayName("First Steps in Recursion")
class RecursionTest {

    @Test
    @DisplayName("Factorial")
    void factorial() {
        assertEquals(1, Recursion.factorial(0));
        assertEquals(24, Recursion.factorial(4));
        assertEquals(2_432_902_008_176_640_000L, Recursion.factorial(20));
    }

    @Test
    @DisplayName("Factorial rejects values out of range")
    void factorialRejectsValuesOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> Recursion.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> Recursion.factorial(21));
    }

    @Test
    @DisplayName("The last call to start is the first to finish")
    void theLastCallToStartIsTheFirstToFinish() {
        var log = new StringBuilder();
        Recursion.countdown(3, log);
        assertEquals("before 3\nbefore 2\nbefore 1\nafter 1\nafter 2\nafter 3\n", log.toString());
    }

    @Test
    @DisplayName("Ways of climbing stairs")
    void waysOfClimbingStairs() {
        assertEquals(1, Recursion.climbStairs(1));
        assertEquals(8, Recursion.climbStairs(5));
        assertEquals(10_946, Recursion.climbStairs(20));
    }
}
