package topics.datastructures.trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * <h2>Trie</h2>
 * <p>
 * A tree of words: each path from the root is the beginning of a word, and the words that begin in the same
 * way share it.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(L)</code> to add and to search a word of <code>L</code> letters, however many words there are.</li>
 * <li>Space: Proportional to the letters of all the words, at most.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/advanced-data-structures/tries">Lesson at learnalgorithms.dev</a>
 */
public class Trie {
    private final TrieNode root = new TrieNode();

    public void add(String word) {
        TrieNode node = root;
        for (char letter : word.toCharArray())
            node = node.children.computeIfAbsent(letter, x -> new TrieNode());
        node.isWord = true;
    }

    public boolean contains(String word) {
        TrieNode node = walk(word);
        return node != null && node.isWord;
    }

    // all the words that begin with `prefix`, in alphabetical order
    public List<String> startingWith(String prefix) {
        List<String> words = new ArrayList<>();
        TrieNode node = walk(prefix);
        if (node != null) collect(node, prefix, words);
        return words;
    }

    // the node at the end of the path, or null if the path does not exist
    private TrieNode walk(String text) {
        TrieNode node = root;
        for (char letter : text.toCharArray()) {
            node = node.children.get(letter);
            if (node == null) return null;
        }
        return node;
    }

    private void collect(TrieNode node, String path, List<String> words) {
        if (node.isWord) words.add(path);
        for (var child : node.children.entrySet())
            collect(child.getValue(), path + child.getKey(), words);
    }

    static class TrieNode {
        Map<Character, TrieNode> children = new TreeMap<>();    // in alphabetical order
        boolean isWord = false;
    }
}
