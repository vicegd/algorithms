package topics.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>Closest Pair of Points</h2>
 * <p>
 * The two halves, and then the strip around the line that separates them, in which each point has at most 7
 * candidates.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n log^2 n)</code>, because the strip is sorted at each level.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/points-in-the-plane#the-closest-pair">Lesson at learnalgorithms.dev</a>
 */
public final class ClosestPair {
    private ClosestPair() { }

    /** The square of the smallest distance between two points {x, y}. */
    public static long closest(int[][] points) {
        int[][] sorted = points.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));    // by x
        return closest(sorted, 0, sorted.length - 1);
    }

    public static long closest(int[][] p, int left, int right) {
        if (left >= right) return Long.MAX_VALUE;    // there is no pair
        int center = left + (right - left) / 2;
        long best = Math.min(closest(p, left, center), closest(p, center + 1, right));

        // the pairs that cross the line: only the points of the strip
        List<int[]> strip = new ArrayList<>();
        for (int i = left; i <= right; i++)
            if (square(p[i][0] - p[center][0]) < best) strip.add(p[i]);
        strip.sort((a, b) -> Integer.compare(a[1], b[1]));             // by y
        for (int i = 0; i < strip.size(); i++)
            for (int j = i + 1; j < strip.size(); j++) {
                if (square(strip.get(j)[1] - strip.get(i)[1]) >= best) break;    // at most 7 turns
                best = Math.min(best, square(strip.get(j)[0] - strip.get(i)[0])
                                    + square(strip.get(j)[1] - strip.get(i)[1]));
            }
        return best;
    }

    private static long square(long x) {
        return x * x;
    }
}
