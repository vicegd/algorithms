package topics.datastructures.queues;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of BalancedBrackets</h2>
 *
 * @author vicegd
 */
@DisplayName("Balanced Brackets with a Stack")
class BalancedBracketsTest {

    @Test
    @DisplayName("Balanced texts")
    void balancedTexts() {
        assertTrue(BalancedBrackets.isBalanced(""));
        assertTrue(BalancedBrackets.isBalanced("{[()]}"));
        assertTrue(BalancedBrackets.isBalanced("f(a[i], {b})"));
    }

    @Test
    @DisplayName("Unbalanced texts")
    void unbalancedTexts() {
        assertFalse(BalancedBrackets.isBalanced("([)]"));
        assertFalse(BalancedBrackets.isBalanced("(("));
        assertFalse(BalancedBrackets.isBalanced(")"));
    }
}
