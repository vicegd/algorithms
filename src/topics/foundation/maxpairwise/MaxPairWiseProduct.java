package topics.foundation.maxpairwise;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h2>Maximum Pairwise Product (overflow example)</h2>
 * <p>
 * Multiplies two fixed integers. It shows <strong>integer overflow</strong>: the
 * product of two <code>int</code> values is computed in 32 bits, so 100,000 &times;
 * 1,000,000 does not fit and the result is wrong. {@link MaxPairWiseProduct2} fixes it.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li><strong>Time Complexity:</strong> <code>O(1)</code> - A single multiplication.</li>
 * <li><strong>Space Complexity:</strong> <code>O(1)</code> - Constant memory.</li>
 * </ul>
 *
 * @author vicegd
 */
public class MaxPairWiseProduct {
    private static final Logger log = LoggerFactory.getLogger(MaxPairWiseProduct.class);
    
    private final int operandA;
    private final int operandB;
    
    /**
     * Uses two fixed values whose product does not fit in an <code>int</code>.
     */
    public MaxPairWiseProduct() {
        this.operandA = 100_000;
        this.operandB = 1_000_000;
    }
    
    /**
     * Multiplies the two values using <code>int</code> arithmetic.
     *
     * @return The product, which overflows and is therefore wrong.
     */
    public int compute() {
        int result = operandA * operandB;
        
        log.info("The result is = {}", result);
        return result;
    }
}