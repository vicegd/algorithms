package topics.greedy.activities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * <h2>Activity Selection (Interval Scheduling)</h2>
 * <p>
 * Chooses as many activities as possible for one room, without overlaps.
 * The greedy criterion "the one that <b>ends</b> first" is always optimal.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n log n)</code>, because of the sorting.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/greedy-algorithms/classic-problems#the-meeting-room">Lesson at learnalgorithms.dev</a>
 */
public final class ActivitySelection {

    private ActivitySelection() { }

    /**
     * @param activities pairs {start, end}; one may start exactly when another ends
     * @return the chosen activities, in order of time
     */
    public static List<int[]> selectActivities(int[][] activities) {
        int[][] sorted = activities.clone();
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));    // by end time
        List<int[]> chosen = new ArrayList<>();
        int freeFrom = Integer.MIN_VALUE;
        for (int[] activity : sorted)
            if (activity[0] >= freeFrom) {    // the room is free
                chosen.add(activity);
                freeFrom = activity[1];
            }
        return chosen;
    }
}
