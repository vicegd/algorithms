package topics.largedata;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * <h2>Tests of LruCache</h2>
 *
 * @author vicegd
 */
@DisplayName("LRU Cache")
class LruCacheTest {
    @Test
    @DisplayName("The requests of the lesson: 5 failures")
    void lesson() {
        var cache = new LruCache(3);
        int failures = 0;
        for (String page : "A B C A D A B".split(" "))
            if (cache.get(page) == null) {
                failures++;
                cache.put(page, 1);
            }
        assertEquals(5, failures);
        assertEquals("D A B", cache.toString());
    }

    @Test
    @DisplayName("Writing an element that is already there does not throw out another")
    void replace() {
        var cache = new LruCache(2);
        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("A", 3);
        assertEquals(3, cache.get("A"));
        assertEquals(2, cache.get("B"));
        assertNull(cache.get("C"));
    }
}
