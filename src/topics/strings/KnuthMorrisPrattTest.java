package topics.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of KnuthMorrisPratt</h2>
 *
 * @author vicegd
 */
@DisplayName("Knuth-Morris-Pratt")
class KnuthMorrisPrattTest {
    @Test
    @DisplayName("The table and the search of the lesson")
    void lesson() {
        assertArrayEquals(new int[] {0, 0, 1, 2, 0}, KnuthMorrisPratt.borders("ababc"));
        assertArrayEquals(new int[] {0, 1, 0, 1, 2, 2}, KnuthMorrisPratt.borders("aabaaa"));
        assertEquals(List.of(2), KnuthMorrisPratt.search("abababcab", "ababc"));
    }

    @Test
    @DisplayName("Random texts, compared with trying every position")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 2000; round++) {
            String text = word(random, 30), pattern = word(random, 1 + random.nextInt(5));
            var expected = new ArrayList<Integer>();
            for (int i = 0; i < text.length(); i++) if (text.startsWith(pattern, i)) expected.add(i);
            assertEquals(expected, KnuthMorrisPratt.search(text, pattern));
        }
    }

    private static String word(Random random, int length) {
        var letters = new StringBuilder();
        for (int i = 0; i < length; i++) letters.append(random.nextBoolean() ? 'a' : 'b');
        return letters.toString();
    }
}
