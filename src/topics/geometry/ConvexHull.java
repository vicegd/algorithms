package topics.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * <h2>Convex Hull (Andrew)</h2>
 * <p>
 * The smallest convex polygon that contains some points: sorts them, and keeps a stack of corners that
 * always turn left.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n log n)</code>.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/points-in-the-plane#the-convex-hull">Lesson at learnalgorithms.dev</a>
 */
public final class ConvexHull {
    private ConvexHull() { }

    /** The corners, counterclockwise; points {x, y}, all different, at least 3. */
    public static List<int[]> convexHull(int[][] points) {
        int[][] sorted = points.clone();
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        List<int[]> hull = half(sorted);       // the lower half
        Collections.reverse(Arrays.asList(sorted));
        hull.addAll(half(sorted));             // the upper half
        return hull;
    }

    private static List<int[]> half(int[][] points) {
        List<int[]> stack = new ArrayList<>();
        for (int[] p : points) {
            while (stack.size() >= 2
                    && turn(stack.get(stack.size() - 2), stack.get(stack.size() - 1), p) <= 0)
                stack.remove(stack.size() - 1);    // it was not a corner
            stack.add(p);
        }
        stack.remove(stack.size() - 1);        // the last one begins the other half
        return stack;
    }

    // positive: left; negative: right; zero: straight on
    private static long turn(int[] a, int[] b, int[] c) {
        return (long) (b[0] - a[0]) * (c[1] - a[1]) - (long) (b[1] - a[1]) * (c[0] - a[0]);
    }
}
