package topics.largedata;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * <h2>External Sorting</h2>
 * <p>
 * Sorts more data than fits in memory: sorted runs, and a single merge that only keeps the first element of
 * each one.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(n log k)</code> to merge <code>k</code> runs with <code>n</code> elements in total.</li>
 * <li>Space: <code>O(k)</code>, besides the result.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/large-data-and-online-decisions/data-that-does-not-fit">Lesson at learnalgorithms.dev</a>
 */
public final class ExternalSort {
    private ExternalSort() { }

    /** Merges sorted runs; in a real program they are files, read block by block. */
    public static List<Integer> mergeRuns(List<List<Integer>> runs) {
        // {value, run}: the first pending element of each run
        PriorityQueue<int[]> first = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        List<Iterator<Integer>> readers = new ArrayList<>();
        for (List<Integer> run : runs) {
            Iterator<Integer> reader = run.iterator();
            if (reader.hasNext()) first.add(new int[] {reader.next(), readers.size()});
            readers.add(reader);
        }
        List<Integer> result = new ArrayList<>();
        while (!first.isEmpty()) {
            int[] smallest = first.poll();
            result.add(smallest[0]);
            Iterator<Integer> reader = readers.get(smallest[1]);
            if (reader.hasNext()) first.add(new int[] {reader.next(), smallest[1]});
        }
        return result;
    }
}
