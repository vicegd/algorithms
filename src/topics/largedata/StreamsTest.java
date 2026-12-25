package topics.largedata;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of Streams</h2>
 *
 * @author vicegd
 */
@DisplayName("Data Streams")
class StreamsTest {
    @Test
    @DisplayName("Every element has the same probability of being chosen")
    void sample() {
        int[] times = new int[10];
        var random = new Random(1);
        for (int i = 0; i < 100_000; i++)
            for (int x : Streams.sample(IntStream.range(0, 10).iterator(), 3, random)) times[x]++;
        for (int t : times) assertTrue(t > 29_000 && t < 31_000);
    }

    @Test
    @DisplayName("No element with more than n / k appearances is lost")
    void frequent() {
        assertEquals(Map.of("a", 2, "d", 1), Streams.frequent(List.of("a b a c a d".split(" ")), 3));
        var random = new Random(1);
        for (int round = 0; round < 500; round++) {
            int k = 2 + random.nextInt(4);
            List<String> stream = random.ints(30, 0, 6).map(x -> Math.min(x, 3)).mapToObj(String::valueOf).toList();
            var candidates = Streams.frequent(stream, k).keySet();
            assertTrue(candidates.size() < k);
            for (String x : new HashSet<>(stream))
                if (stream.stream().filter(x::equals).count() * k > 30) assertTrue(candidates.contains(x));
        }
    }
}
