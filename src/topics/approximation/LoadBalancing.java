package topics.approximation;

import java.util.Arrays;

/**
 * <h2>Sharing Work among Machines</h2>
 * <p>
 * Gives each task to the machine with the least work. It is never worse than twice the best distribution,
 * and 4/3 if the tasks go from the longest to the shortest.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n * m)</code> for <code>n</code> tasks and <code>m</code> machines.</li>
 * <li>Space: <code>O(m)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/randomness-and-approximation/approximation-algorithms#sharing-the-work">Lesson at learnalgorithms.dev</a>
 */
public final class LoadBalancing {
    private LoadBalancing() { }

    /** Returns when the last machine finishes. */
    public static int share(int[] tasks, int machines) {
        int[] load = new int[machines];
        for (int task : tasks) {
            int freest = 0;    // with many machines, use a heap
            for (int m = 1; m < machines; m++)
                if (load[m] < load[freest]) freest = m;
            load[freest] += task;
        }
        return Arrays.stream(load).max().getAsInt();
    }
}
