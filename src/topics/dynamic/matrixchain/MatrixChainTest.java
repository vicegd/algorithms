package topics.dynamic.matrixchain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of MatrixChain</h2>
 *
 * @author vicegd
 */
@DisplayName("Matrix Chain")
class MatrixChainTest {
    @Test
    @DisplayName("The matrices of the lesson, and the example of CLRS")
    void lesson() {
        assertEquals(11_000, MatrixChain.matrixChain(new int[] {10, 100, 5, 50, 20}));
        assertEquals(15_125, MatrixChain.matrixChain(new int[] {30, 35, 15, 5, 10, 20, 25}));
        assertEquals(0, MatrixChain.matrixChain(new int[] {3, 4}));
    }
}
