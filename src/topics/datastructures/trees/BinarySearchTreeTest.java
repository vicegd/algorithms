package topics.datastructures.trees;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of BinarySearchTree</h2>
 *
 * @author vicegd
 */
@DisplayName("Binary Search Tree")
class BinarySearchTreeTest {
    private static BinarySearchTree treeOf(int... values) {
        var tree = new BinarySearchTree();
        for (int value : values) tree.add(value);
        return tree;
    }

    @Test
    @DisplayName("The order of arrival decides the height")
    void theOrderOfArrivalDecidesTheHeight() {
        var balanced = treeOf(40, 20, 60, 10, 30, 50, 70, 40);
        var degenerate = treeOf(10, 20, 30, 40, 50, 60, 70);
        assertEquals(List.of(10, 20, 30, 40, 50, 60, 70), balanced.inOrder());
        assertEquals(balanced.inOrder(), degenerate.inOrder());
        assertEquals(2, balanced.height());
        assertEquals(6, degenerate.height());
    }

    @Test
    @DisplayName("Search")
    void search() {
        var tree = treeOf(50, 30, 70, 60, 80, 65);
        assertTrue(tree.contains(65));
        assertFalse(tree.contains(55));
        assertEquals(3, tree.height());
        assertEquals(-1, treeOf().height());
        assertFalse(treeOf().contains(1));
    }
}
