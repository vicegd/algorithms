package topics.datastructures.disjointsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of UnionFind</h2>
 *
 * @author vicegd
 */
@DisplayName("Disjoint Sets (Union-Find)")
class UnionFindTest {

    @Test
    @DisplayName("Groups of friends")
    void groupsOfFriends() {
        var sets = new UnionFind(8);
        int[][] friendships = {{0, 1}, {2, 3}, {1, 3}, {4, 5}, {6, 4}};
        for (int[] pair : friendships) assertTrue(sets.union(pair[0], pair[1]));
        assertFalse(sets.union(0, 2));
        assertEquals(3, sets.groups());
        assertTrue(sets.connected(0, 3));
        assertFalse(sets.connected(0, 7));
    }

    @Test
    @DisplayName("A long chain of unions")
    void aLongChainOfUnions() {
        int n = 100_000;
        var sets = new UnionFind(n);
        for (int i = 1; i < n; i++) sets.union(i - 1, i);
        assertEquals(1, sets.groups());
        assertTrue(sets.connected(0, n - 1));
    }
}
