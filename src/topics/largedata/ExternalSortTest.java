package topics.largedata;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of ExternalSort</h2>
 *
 * @author vicegd
 */
@DisplayName("External Sorting")
class ExternalSortTest {
    @Test
    @DisplayName("The runs of the lesson")
    void lesson() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9), ExternalSort.mergeRuns(List.of(List.of(2, 7, 9), List.of(1, 4, 8), List.of(3, 5, 6))));
    }

    @Test
    @DisplayName("Random runs, some of them empty")
    void random() {
        var random = new Random(1);
        for (int round = 0; round < 200; round++) {
            var runs = new ArrayList<List<Integer>>();
            var all = new ArrayList<Integer>();
            for (int r = random.nextInt(6); r >= 0; r--) {
                var run = random.ints(random.nextInt(10), 0, 50).sorted().boxed().toList();
                runs.add(run);
                all.addAll(run);
            }
            all.sort(null);
            assertEquals(all, ExternalSort.mergeRuns(runs));
        }
    }
}
