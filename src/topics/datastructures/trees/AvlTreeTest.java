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
 * <h2>Tests of AvlTree</h2>
 *
 * @author vicegd
 */
@DisplayName("AVL Tree")
class AvlTreeTest {
    @Test
    @DisplayName("The additions of the lesson")
    void lesson() {
        var tree = new AvlTree();
        for (int x : new int[] {10, 20, 30, 40, 50, 60}) tree.add(x);
        assertEquals(40, tree.root.value);
        assertEquals(2, tree.root.height);
        var doubleRotation = new AvlTree();
        for (int x : new int[] {50, 20, 30}) doubleRotation.add(x);
        assertEquals(30, doubleRotation.root.value);
    }

    @Test
    @DisplayName("A million values in order: the smallest possible height")
    void sorted() {
        var tree = new AvlTree();
        for (int i = 1; i <= 1_000_000; i++) tree.add(i);
        assertEquals(19, tree.root.height);
    }

    @Test
    @DisplayName("Random values: in order, and balanced in every node")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 200; round++) {
            var tree = new AvlTree();
            var expected = new TreeSet<Integer>();
            for (int i = 0; i < 100; i++) {
                int x = random.nextInt(150);
                tree.add(x);
                expected.add(x);
            }
            var values = new ArrayList<Integer>();
            check(tree.root, values);
            assertEquals(new ArrayList<>(expected), values);
        }
    }

    /** Returns the real height of the subtree, after checking it. */
    private static int check(AvlTree.AvlNode node, List<Integer> values) {
        if (node == null) return -1;
        int left = check(node.left, values);
        values.add(node.value);
        int right = check(node.right, values);
        assertTrue(Math.abs(left - right) <= 1);
        assertEquals(1 + Math.max(left, right), node.height);
        return node.height;
    }
}
