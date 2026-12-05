package topics.branchandbound.stringinterleaving;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Validation Suite for State Space Search (B&amp;B Architecture)</h2>
 * <p>
 * Proves that bypassing the pruning limit correctly allows the algorithm to 
 * exhaustively find all permutations.
 * </p>
 *
 * @author vicegd
 */
@DisplayName("String Interleaving Generator (Branch & Bound Arch)")
class StringInterleavingGeneratorTest {
    private static final Logger log = LoggerFactory.getLogger(StringInterleavingGeneratorTest.class);

    @Test
    @DisplayName("Should explore all branches and find exactly 2002 permutations without pruning")
    void shouldFindAllPermutationsWithoutPruning() {
        String a = "HELLO";
        String b = "EVERYBODY";
        
        // null: use the default heap
        StringInterleavingGenerator engine = new StringInterleavingGenerator(a, b, null);
        
        log.trace("Starting State Space Search. Pruning is DISABLED.");
        engine.branchAndBound(engine.getRootNode());
        
        int resultCount = engine.getSolutionCount();
        log.trace("Search exhausted. Total permutations found: {}", resultCount);
        
        // Formula: 14! / (5! * 9!) = 2002
        assertEquals(2002, resultCount, "Algorithm pruned paths prematurely. Generation must be exhaustive.");
    }
}