package topics.foundation.maxpairwise;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Validation Suite for Maximum Pairwise Product (Native 64-bit)</h2>
 * <p>
 * Verifies the product calculation: since the operands are <code>long</code>,
 * the multiplication is done in 64 bits and does not overflow.
 * </p>
 *
 * @author vicegd
 */
class MaxPairWiseProductTest2 {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProductTest2.class);

    /**
     * <p><strong>Scenario:</strong> Computing the product of 100,000 and 1,000,000 using native long types.</p>
     * <p><strong>Expected Outcome:</strong> The result matches 
     * the expected 100,000,000,000.</p>
     */
    @Test
    void shouldAccuratelyComputeLargeProductNatively() {
        log.trace("Executing Native 64-bit Overflow Resolution Validation");
        
        var calculator = new MaxPairWiseProduct2();
        long result = calculator.compute();
        
        assertEquals(100_000_000_000L, result, 
            "The native 64-bit operands must accurately compute to exactly 100,000,000,000 without arithmetic truncation.");
    }
}