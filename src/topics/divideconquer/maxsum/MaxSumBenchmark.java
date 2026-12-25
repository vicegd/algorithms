package topics.divideconquer.maxsum;

import java.util.concurrent.ThreadLocalRandom;

/**
 * <h2>Empirical Runtime Analysis for Maximum Subarray Sum</h2>
 * <p>
 * This benchmarking utility shows the performance differences 
 * between algorithmic complexities: Cubic O(N&sup3;), Quadratic O(N&sup2;), 
 * Linearithmic O(N log N), and Linear O(N).
 * </p>
 *
 * <h3>Educational Note</h3>
 * <p>
 * The execution loop stops at N = 4096. 
 * If allowed to scale indefinitely, the O(N&sup3;) algorithm would cause 
 * the CPU to hang for hours due to combinatorial explosion.
 * </p>
 *
 * @author vicegd
 */
public class MaxSumBenchmark {
    public static void main(String[] args) {
        MaxSum engine = new MaxSum();

        System.out.println("=======================================================================");
        System.out.println("   BENCHMARKING MAXIMUM SUBARRAY SUM: O(N³) vs O(N²) vs O(N log N) vs O(N)");
        System.out.println("=======================================================================");
        System.out.printf("%-12s | %-15s | %-15s | %-15s | %-15s%n", "Array Size", "Cubic O(N³)", "Quadratic O(N²)", "D&C O(N log N)", "Kadane O(N)");
        System.out.println("-----------------------------------------------------------------------");

        // Capped at 4096 to prevent the Cubic algorithm from freezing the execution environment.
        for (int n = 10; n <= 4096; n *= 2) {
            int[] v = new int[n];
            
            // Use positive and negative values (needed for this problem)
            for (int i = 0; i < n; i++) {
                v[i] = ThreadLocalRandom.current().nextInt(-1000, 1000);
            }

            // 1. Measure Cubic Time O(N³)
            long t1 = System.currentTimeMillis();
            engine.maxSubarrayCubic(v);
            long t2 = System.currentTimeMillis();

            // 2. Measure Quadratic Time O(N²)
            long t3 = System.currentTimeMillis();
            engine.maxSubarrayQuadratic(v);
            long t4 = System.currentTimeMillis();

            // 3. Measure Divide & Conquer Time O(N log N)
            long t5 = System.currentTimeMillis();
            engine.maxSubarrayDivideAndConquer(v);
            long t6 = System.currentTimeMillis();

            // 4. Measure Linear Time O(N)
            long t7 = System.currentTimeMillis();
            engine.maxSubarrayLinear(v);
            long t8 = System.currentTimeMillis();

            // Output formatted results
            System.out.printf("N = %-8d | %-12d ms | %-12d ms | %-12d ms | %-12d ms%n", 
                              n, (t2 - t1), (t4 - t3), (t6 - t5), (t8 - t7));
        }
        System.out.println("=======================================================================");
    }
}