package topics.largedata;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/**
 * <h2>Data Streams</h2>
 * <p>
 * Two algorithms that see each element once: a fair sample (reservoir sampling), and the candidates to be
 * the most frequent elements (Misra-Gries).
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n)</code>.</li>
 * <li>Space: <code>O(k)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/large-data-and-online-decisions/data-that-passes-once">Lesson at learnalgorithms.dev</a>
 */
public final class Streams {
    private Streams() { }

    /** K elements of the stream, all with the same probability. */
    public static List<Integer> sample(Iterator<Integer> stream, int k, Random random) {
        List<Integer> chosen = new ArrayList<>();
        int seen = 0;
        while (stream.hasNext()) {
            int value = stream.next();
            seen++;
            if (chosen.size() < k) {
                chosen.add(value);                  // the first k, always
            } else {
                int place = random.nextInt(seen);   // from 0 to seen - 1
                if (place < k) chosen.set(place, value);    // probability k / seen
            }
        }
        return chosen;
    }

    /** Candidates to appear more than n / k times, with only k - 1 counters. */
    public static Map<String, Integer> frequent(Iterable<String> stream, int k) {
        Map<String, Integer> counters = new TreeMap<>();
        for (String x : stream) {
            if (counters.containsKey(x) || counters.size() < k - 1) {
                counters.merge(x, 1, Integer::sum);
            } else {
                counters.replaceAll((key, count) -> count - 1);    // k different ones go away
                counters.values().removeIf(count -> count == 0);
            }
        }
        return counters;
    }
}
