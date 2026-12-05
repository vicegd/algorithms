package topics.branchandbound.stringinterleaving;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import topics.backtracking.stringinterleaving.StringInterleavingGenerator;

/**
 * <h2>String Interleaving Benchmark Across Techniques</h2>
 * <p>
 * Compares the performance of several algorithm design techniques on the same problem.
 * </p>
 *
 * <h3>Phases of the Benchmark:</h3>
 * <ol>
 * <li><strong>Generation Phase:</strong> Compares Backtracking (depth-first) and Branch &amp; Bound (best-first,
 * with a priority queue) for generating all the valid interleavings. It shows the
 * overhead of maintaining the priority queue.</li>
 * <li><strong>Validation Phase:</strong> Compares plain recursion (Divide &amp; Conquer) and Dynamic Programming
 * for checking the generated interleavings. It shows the benefit of storing the
 * results of the subproblems.</li>
 * </ol>
 *
 * @author vicegd
 */
public class StringInterleavingBenchmark {
    public static void main(String[] args) {
        // SAFETY LIMIT: n=10 generates 184,756 combinations.
        // n=12 would generate 2,704,156 combinations (High risk of OutOfMemoryError in B&B Heap)
        int n = 10; 
        String a = generateRandomWord(n);
        String b = generateRandomWord(n);

        System.out.println("==========================================================================");
        System.out.println("        MASTER BENCHMARK: STRING INTERLEAVING PARADIGMS");
        System.out.println("==========================================================================");
        System.out.printf("Word A (Size %d): %s%n", n, a);
        System.out.printf("Word B (Size %d): %s%n", n, b);
        System.out.println("--------------------------------------------------------------------------");

        /* ==========================================================
         * PHASE 1: GENERATION (Backtracking vs Branch and Bound)
         * ========================================================== */
        System.out.println("[PHASE 1] GENERATION OF ALL COMBINATIONS");
        
        // 1. Backtracking (Depth-First Search)
        StringInterleavingGenerator generatorBacktracking = new StringInterleavingGenerator();
        long t1 = System.currentTimeMillis();
        List<String> solutions = generatorBacktracking.generateAllInterleavings(a, b);
        long t2 = System.currentTimeMillis();
        long timeBacktracking = t2 - t1;
        
        System.out.printf("Total valid interleavings: %,d%n", solutions.size());
        System.out.printf("-> Pure Backtracking (DFS) Time : %d ms%n", timeBacktracking);

        // 2. Branch and Bound (State Space Search via Priority Queue)
        // null: use the default heap
        topics.branchandbound.stringinterleaving.StringInterleavingGenerator generatorBB = new topics.branchandbound.stringinterleaving.StringInterleavingGenerator(a, b, null);
        t1 = System.currentTimeMillis();
        generatorBB.branchAndBound(generatorBB.getRootNode());
        t2 = System.currentTimeMillis();
        long timeBB = t2 - t1;
        
        System.out.printf("-> Branch & Bound (Heap) Time   : %d ms (note the overhead of the heap)%n", timeBB);
        System.out.println("--------------------------------------------------------------------------");

        /* ==========================================================
         * PHASE 2: VALIDATION (Divide & Conquer vs Dynamic Programming)
         * ========================================================== */
        System.out.println("[PHASE 2] VALIDATION OF ALL GENERATED STRINGS");

        // 1. Pure Recursion (Divide & Conquer)
        topics.divideconquer.stringinterleaving.StringInterleaving checkerRecursive = new topics.divideconquer.stringinterleaving.StringInterleaving();
        t1 = System.currentTimeMillis();
        for (String sol : solutions) {
            checkerRecursive.isInterleaved(a, b, sol); 
        }
        t2 = System.currentTimeMillis();
        long timeRecursive = t2 - t1;
        
        System.out.printf("-> Divide & Conquer Time        : %d ms%n", timeRecursive);

        // 2. Dynamic Programming (Tabulation/Memoization)
        topics.dynamic.stringinterleaving.StringInterleaving checkerDP = new topics.dynamic.stringinterleaving.StringInterleaving();
        t1 = System.currentTimeMillis();
        for (String sol : solutions) {
            checkerDP.isInterleaved(a, b, sol);
        }
        t2 = System.currentTimeMillis();
        long timeDP = t2 - t1;
        
        System.out.printf("-> Dynamic Programming Time     : %d ms%n", timeDP);
        System.out.println("==========================================================================");
    }

    /**
     * Generates a random lowercase string of a specific length using modern ThreadLocalRandom.
     */
    public static String generateRandomWord(int n) {
        StringBuilder buffer = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            // ASCII 97 ('a') to 122 ('z')
            int randomAscii = ThreadLocalRandom.current().nextInt(97, 123);
            buffer.append((char) randomAscii);
        }
        return buffer.toString();
    }
}