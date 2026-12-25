package topics.backtracking.games;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Tests of TicTacToe</h2>
 *
 * @author vicegd
 */
@DisplayName("Tic-tac-toe")
class TicTacToeTest {
    @Test
    @DisplayName("If both play well, it is a draw")
    void draw() {
        assertEquals(0, TicTacToe.minimax(new int[9], 1));
        assertEquals(0, TicTacToe.alphaBeta(new int[9], 1, -2, 2));
    }

    @Test
    @DisplayName("Alpha-beta gives the same value as minimax in random positions")
    void same() {
        var random = new Random(1);
        for (int round = 0; round < 300; round++) {
            int[] board = new int[9];
            int player = 1;
            for (int moves = 2 + random.nextInt(6); moves > 0 && TicTacToe.winner(board) == 0; moves--) {
                int cell = random.nextInt(9);
                if (board[cell] != 0) continue;
                board[cell] = player;
                player = -player;
            }
            int[] before = board.clone();
            assertEquals(TicTacToe.minimax(board, player), TicTacToe.alphaBeta(board, player, -2, 2));
            assertArrayEquals(before, board);
        }
    }
}
