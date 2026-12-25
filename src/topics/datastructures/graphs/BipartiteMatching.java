package topics.datastructures.graphs;

import java.util.Arrays;

/**
 * <h2>Bipartite Matching</h2>
 * <p>
 * Gives a task to as many people as possible. If a task is taken, asks whoever has it to look for another
 * one.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n * m)</code> for <code>n</code> people and <code>m</code> pairs of person and task.</li>
 * <li>Space: <code>O(n + t)</code> for <code>t</code> tasks.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/graphs-text-and-geometry/maximum-flow#matching-who-does-what">Lesson at learnalgorithms.dev</a>
 */
public final class BipartiteMatching {
    private BipartiteMatching() { }

    /** Knows[p]: the tasks that person p can do; returns who does each task, or -1. */
    public static int[] assign(int[][] knows, int tasks) {
        int[] doneBy = new int[tasks];
        Arrays.fill(doneBy, -1);
        for (int person = 0; person < knows.length; person++)
            findTask(knows, person, doneBy, new boolean[tasks]);
        return doneBy;
    }

    private static boolean findTask(int[][] knows, int person, int[] doneBy, boolean[] asked) {
        for (int task : knows[person]) {
            if (asked[task]) continue;
            asked[task] = true;
            // free, or the one who has it can find another
            if (doneBy[task] == -1 || findTask(knows, doneBy[task], doneBy, asked)) {
                doneBy[task] = person;
                return true;
            }
        }
        return false;
    }
}
