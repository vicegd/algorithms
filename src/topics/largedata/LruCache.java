package topics.largedata;

import java.util.LinkedHashMap;

/**
 * <h2>LRU Cache</h2>
 * <p>
 * Keeps the elements used most recently. When it is full, the one that has not been used for the longest
 * time goes out.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(1)</code> per request, on average.</li>
 * <li>Space: <code>O(k)</code> for <code>k</code> places.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/large-data-and-online-decisions/deciding-without-the-future#an-lru-cache-in-constant-time">Lesson at learnalgorithms.dev</a>
 */
public class LruCache {
    private final int places;
    private final LinkedHashMap<String, Integer> data = new LinkedHashMap<>();    // from the oldest use to the newest

    public LruCache(int places) { this.places = places; }

    // the value, or null if it is not in the cache
    public Integer get(String key) {
        Integer value = data.remove(key);
        if (value != null) data.put(key, value);    // now it is the most recent
        return value;
    }

    public void put(String key, int value) {
        data.remove(key);
        if (data.size() == places) {
            String oldest = data.keySet().iterator().next();
            data.remove(oldest);
        }
        data.put(key, value);
    }

    @Override public String toString() { return String.join(" ", data.keySet()); }
}
