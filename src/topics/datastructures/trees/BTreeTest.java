package topics.datastructures.trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of BTree</h2>
 *
 * @author vicegd
 */
@DisplayName("B-Tree")
class BTreeTest {
    @Test
    @DisplayName("The first split goes to a new root")
    void lesson() {
        var tree = new BTree();
        for (int key = 10; key <= 80; key += 10) tree.add(key);
        assertEquals(List.of(30, 60), tree.root.keys);
        assertEquals(List.of(40, 50), tree.root.children.get(1).keys);
    }

    @Test
    @DisplayName("Random keys: all of them are found, and the rules are met")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 100; round++) {
            var tree = new BTree();
            var expected = new TreeSet<Integer>();
            for (int i = 0; i < 300; i++) {
                int x = random.nextInt(500);
                tree.add(x);
                expected.add(x);
            }
            for (int x = 0; x < 500; x++) assertEquals(expected.contains(x), tree.contains(x));
            var keys = new ArrayList<Integer>();
            check(tree.root, true, keys);
            assertEquals(new ArrayList<>(expected), keys);
        }
    }

    /** Returns the depth of the leaves, after checking that all of them have the same. */
    private static int check(BTree.BNode node, boolean root, List<Integer> keys) {
        assertTrue(node.keys.size() <= BTree.MAX && (root || node.keys.size() >= BTree.MAX / 2));
        if (node.children.isEmpty()) {
            keys.addAll(node.keys);
            return 0;
        }
        assertEquals(node.keys.size() + 1, node.children.size());
        int depth = check(node.children.get(0), false, keys);
        for (int i = 0; i < node.keys.size(); i++) {
            keys.add(node.keys.get(i));
            assertEquals(depth, check(node.children.get(i + 1), false, keys));
        }
        return depth + 1;
    }
}
