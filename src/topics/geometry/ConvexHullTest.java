package topics.geometry;

import java.util.Random;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h2>Tests of ConvexHull</h2>
 *
 * @author vicegd
 */
@DisplayName("Convex Hull")
class ConvexHullTest {
    @Test
    @DisplayName("The points inside and on the sides are not corners")
    void square() {
        int[][] hull = ConvexHull.convexHull(new int[][] {{0, 0}, {2, 0}, {1, 0}, {2, 2}, {0, 2}, {1, 1}}).toArray(new int[0][]);
        assertArrayEquals(new int[][] {{0, 0}, {2, 0}, {2, 2}, {0, 2}}, hull);
    }

    @Test
    @DisplayName("Random points: all of them are on the left of every side")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 300; round++) {
            int[][] points = IntStream.range(0, 30).map(i -> random.nextInt(400)).distinct()
                    .mapToObj(k -> new int[] {k / 20, k % 20}).toArray(int[][]::new);
            var hull = ConvexHull.convexHull(points);
            for (int i = 0; i < hull.size(); i++) {
                int[] a = hull.get(i), b = hull.get((i + 1) % hull.size());
                for (int[] p : points)
                    assertTrue((b[0] - a[0]) * (p[1] - a[1]) - (b[1] - a[1]) * (p[0] - a[0]) >= 0);
            }
        }
    }
}
