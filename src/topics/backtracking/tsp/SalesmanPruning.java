package topics.backtracking.tsp;

/**
 * <h2>Traveling Salesman with Pruning</h2>
 * <p>
 * This class adds <b>pruning</b> to the backtracking search: it discards branches that exceed 
 * the current {@code bestCost}.
 * </p>
 * <h3>Pruning Rule</h3>
 * <p>
 * If {@code currentCost + edgeCost >= bestCost}, we stop exploring this path. 
 * This is the pruning that makes this algorithm usable for slightly larger N.
 * </p>
 */
public class SalesmanPruning extends Salesman {

    public SalesmanPruning(int n, int source, int[][] weights) {
        super(n, source, weights);
    }

    @Override
    protected void backtrack(int current) {
        // Base case: Cycle completed
        if (length == n - 1) {
            super.backtrack(current);
            return;
        }

        // Recursive step WITH PRUNING
        for (int nextNode = 0; nextNode < n; nextNode++) {
            if (!mark[nextNode] && weights[current][nextNode] != -1) {
                int nextCost = cost + weights[current][nextNode];
                
                // PRUNING: Only explore if this branch is promising
                if (nextCost < bestCost) {
                    // Choose
                    mark[nextNode] = true;
                    path[++length] = nextNode;
                    cost = nextCost;

                    backtrack(nextNode);

                    // Un-choose
                    cost -= weights[current][nextNode];
                    length--;
                    mark[nextNode] = false;
                }
            }
        }
    }
}