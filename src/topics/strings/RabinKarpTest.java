package topics.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of RabinKarp</h2>
 *
 * @author vicegd
 */
@DisplayName("Rabin-Karp")
class RabinKarpTest {
    @Test
    @DisplayName("A rotation, and a pattern longer than the text")
    void simple() {
        assertEquals(List.of(3), RabinKarp.search("waterbottlewaterbottle", "erbottlewat"));
        assertEquals(List.of(), RabinKarp.search("ab", "abc"));
    }

    @Test
    @DisplayName("Random texts, compared with trying every position")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 2000; round++) {
            String text = word(random, 30), pattern = word(random, 1 + random.nextInt(5));
            var expected = new ArrayList<Integer>();
            for (int i = 0; i < text.length(); i++) if (text.startsWith(pattern, i)) expected.add(i);
            assertEquals(expected, RabinKarp.search(text, pattern));
        }
    }

    private static String word(Random random, int length) {
        var letters = new StringBuilder();
        for (int i = 0; i < length; i++) letters.append(random.nextBoolean() ? 'a' : 'b');
        return letters.toString();
    }
}
