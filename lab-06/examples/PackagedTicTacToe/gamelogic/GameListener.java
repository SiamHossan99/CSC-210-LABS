package gamelogic;

/**
 * Receives notifications when the game state changes.
 */
public interface GameListener {

    /**
     * Called after a successful move.
     * @param index position on the board
     * @param who player who made the move
     */
    void onMove(int index, TicTacToeGame.Mark who);

    /**
     * Called when the game ends.
     * @param winner winning player or EMPTY for a draw
     */
    void onGameOver(TicTacToeGame.Mark winner);

    /**
     * Called when a new game begins.
     * @param starting player who starts the game
     */
    void onReset(TicTacToeGame.Mark starting);
}
