package topics.datastructures.hashing;

import java.util.HashSet;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of IntHashSet</h2>
 *
 * @author vicegd
 */
@DisplayName("Hash Set with Chaining")
class IntHashSetTest {

    @Test
    @DisplayName("Same behavior as HashSet")
    void sameBehaviorAsHashset() {
        var set = new IntHashSet();
        var expected = new HashSet<Integer>();
        var random = new Random(1);
        for (int i = 0; i < 20_000; i++) {
            int value = random.nextInt(-500, 500);
            if (random.nextBoolean()) assertEquals(expected.add(value), set.add(value));
            else assertEquals(expected.remove(value), set.remove(value));
            assertEquals(expected.size(), set.size());
        }
        for (int value = -500; value < 500; value++)
            assertEquals(expected.contains(value), set.contains(value));
    }

    @Test
    @DisplayName("Values that collide")
    void valuesThatCollide() {
        var set = new IntHashSet();
        for (int x : new int[] {7, 14, 21, 28}) assertTrue(set.add(x));
        assertFalse(set.add(14));
        assertTrue(set.contains(28));
        assertFalse(set.contains(35));
    }
}
