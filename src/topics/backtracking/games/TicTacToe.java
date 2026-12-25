package topics.backtracking.games;

/**
 * <h2>Tic-tac-toe with Minimax and Alpha-Beta Pruning</h2>
 * <p>
 * The value of a position if both play perfectly, exploring the complete tree, or without looking at what
 * cannot change the result.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>Time: <code>O(b^d)</code> for <code>b</code> moves per position and <code>d</code> moves ahead; alpha-beta, about the square root of that in the best case.</li>
 * <li>Space: <code>O(d)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/backtracking/games-and-minimax">Lesson at learnalgorithms.dev</a>
 */
public final class TicTacToe {
    private TicTacToe() { }

    private static final int[][] LINES = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};

    /** 1 or -1 if somebody has a complete line; 0 if not. */
    public static int winner(int[] board) {
        for (int[] line : LINES) {
            int sum = board[line[0]] + board[line[1]] + board[line[2]];
            if (Math.abs(sum) == 3) return sum / 3;
        }
        return 0;
    }

    /** The value of the board if it is the turn of `player` (1: me; -1: my rival). */
    public static int minimax(int[] board, int player) {
        int result = winner(board);
        if (result != 0) return result;
        int best = -2 * player;    // worse than any result
        for (int cell = 0; cell < 9; cell++)
            if (board[cell] == 0) {
                board[cell] = player;                    // do the move
                int value = minimax(board, -player);
                board[cell] = 0;                         // undo it
                best = player == 1 ? Math.max(best, value) : Math.min(best, value);
            }
        return Math.abs(best) == 2 ? 0 : best;           // no cells left: a draw
    }

    /** Like minimax, but it does not look at what cannot change the result. */
    public static int alphaBeta(int[] board, int player, int alpha, int beta) {
        int result = winner(board);
        if (result != 0) return result;
        boolean full = true;
        for (int cell = 0; cell < 9; cell++) {
            if (board[cell] != 0) continue;
            full = false;
            board[cell] = player;
            int value = alphaBeta(board, -player, alpha, beta);
            board[cell] = 0;
            if (player == 1) alpha = Math.max(alpha, value);
            else beta = Math.min(beta, value);
            if (alpha >= beta) break;    // nobody will let us get here
        }
        if (full) return 0;
        return player == 1 ? alpha : beta;
    }
}
