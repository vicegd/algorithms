package topics.datastructures.arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <h2>Tests of DynamicArray</h2>
 *
 * @author vicegd
 */
@DisplayName("Dynamic Array")
class DynamicArrayTest {

    @Test
    @DisplayName("Insert and remove in the middle")
    void insertAndRemoveInTheMiddle() {
        var array = new DynamicArray();
        for (int x : new int[] {10, 20, 30, 40}) array.add(x);
        array.insert(1, 15);
        array.insert(0, 5);
        assertEquals(20, array.remove(3));
        var values = new int[array.size()];
        for (int i = 0; i < values.length; i++) values[i] = array.get(i);
        assertArrayEquals(new int[] {5, 10, 15, 30, 40}, values);
    }

    @Test
    @DisplayName("Doubling copies about one element per addition")
    void doublingCopiesAboutOneElementPerAddition() {
        var array = new DynamicArray();
        for (int i = 0; i < 1_000_000; i++) array.add(i);
        assertEquals(1_048_575, array.copies());
    }

    @Test
    @DisplayName("Positions out of range")
    void positionsOutOfRange() {
        var array = new DynamicArray();
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> array.insert(1, 7));
    }
}
