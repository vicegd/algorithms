package topics.datastructures.trees;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of Trie</h2>
 *
 * @author vicegd
 */
@DisplayName("Trie")
class TrieTest {
    @Test
    @DisplayName("The words of the lesson")
    void lesson() {
        var trie = new Trie();
        for (String word : "dog car care do cat card".split(" ")) trie.add(word);
        assertEquals(List.of("car", "card", "care"), trie.startingWith("car"));
        assertEquals(List.of("car", "card", "care", "cat", "do", "dog"), trie.startingWith(""));
        assertEquals(List.of(), trie.startingWith("x"));
        assertTrue(trie.contains("car"));
        assertFalse(trie.contains("ca"));
        assertFalse(trie.contains("cards"));
    }
}
