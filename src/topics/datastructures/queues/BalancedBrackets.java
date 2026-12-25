package topics.datastructures.queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <h2>Balanced Brackets with a Stack</h2>
 * <p>
 * Checks that every bracket of a text is closed in the right order. A closing bracket must
 * match the most recent one still open, which is the one at the top of the stack.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n)</code>, because each bracket is pushed and popped at most once.</li>
 * <li>Space: <code>O(n)</code> for the stack.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/stacks-and-queues">Lesson at learnalgorithms.dev</a>
 */
public final class BalancedBrackets {

    private static final String OPENING = "([{";
    private static final String CLOSING = ")]}";

    private BalancedBrackets() { }

    /**
     * Checks the brackets of a text; the other characters are ignored.
     *
     * @param text text to check
     * @return <code>true</code> if the brackets are balanced
     */
    public static boolean isBalanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (OPENING.indexOf(c) >= 0)
                stack.push(c);
            else if (CLOSING.indexOf(c) >= 0) {
                if (stack.isEmpty()) return false;    // nothing to close
                if (OPENING.indexOf(stack.pop()) != CLOSING.indexOf(c)) return false;
            }
        }
        return stack.isEmpty();    // was everything closed?
    }
}
