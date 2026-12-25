package topics.largedata;

/**
 * <h2>Bloom Filter</h2>
 * <p>
 * Remembers which texts have been added with a few bits for each one. It never forgets any, but it may say
 * that it has seen one that it has not.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(k)</code> with <code>k</code> functions.</li>
 * <li>Space: About 10 bits per element for 1% of false positives.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/large-data-and-online-decisions/data-that-passes-once#bloom-filters-remembering-without-storing">Lesson at learnalgorithms.dev</a>
 */
public class BloomFilter {
    private final boolean[] bits;    // in a real one, 8 of them in each byte
    private final int functions;

    public BloomFilter(int size, int functions) {
        bits = new boolean[size];
        this.functions = functions;
    }

    public void add(String text) {
        for (int i = 1; i <= functions; i++) bits[position(text, i)] = true;
    }

    // false: surely not. true: probably yes
    public boolean mayContain(String text) {
        for (int i = 1; i <= functions; i++)
            if (!bits[position(text, i)]) return false;
        return true;
    }

    // a different function for each i
    private int position(String text, int i) {
        int h = i * 0x9E3779B1;
        for (char c : text.toCharArray()) h = (h ^ c) * 16777619;
        h ^= h >>> 15;
        return Integer.remainderUnsigned(h, bits.length);
    }
}
