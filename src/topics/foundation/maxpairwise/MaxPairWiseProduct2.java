package topics.foundation.maxpairwise;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Maximum Pairwise Product (64-bit arithmetic)</h2>
 * <p>
 * Multiplies two fixed integers. Unlike {@link MaxPairWiseProduct}, the operands
 * are <code>long</code> (64 bits), so the product does not overflow and no cast
 * is needed.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(1)</code> - A single multiplication.</li>
 * <li><strong>Space Complexity:</strong> <code>O(1)</code> - Constant memory.</li>
 * </ul>
 *
 * @author vicegd
 */
public class MaxPairWiseProduct2 {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProduct2.class);
    
    private final long operandA;
    private final long operandB;
    
    /**
     * Uses the same two values as {@link MaxPairWiseProduct}, stored as <code>long</code>.
     */
    public MaxPairWiseProduct2() {
        this.operandA = 100_000L;
        this.operandB = 1_000_000L;
    }
    
    /**
     * Multiplies the two values using <code>long</code> arithmetic.
     * <p>
     * <strong>Note:</strong> the largest <code>int</code> is 2,147,483,647, while the largest
     * <code>long</code> is 9,223,372,036,854,775,807, so the result 100,000,000,000 fits.
     * </p>
     *
     * @return The exact product.
     */
    public long compute() {
        long result = operandA * operandB;
        log.info("The computed result is = {}", result);
        return result;
    }
}