package gamelogic;

/**
 * Represents a computer opponent in Tic-Tac-Toe.
 */
public interface Opponent {

    /**
     * Chooses the next move for the opponent.
     * @param game current Tic-Tac-Toe game
     * @param me mark used by the opponent
     * @return selected board position from 0 to 8
     */
    int chooseMove(TicTacToeGame game, TicTacToeGame.Mark me);
}
