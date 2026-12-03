package userinterface;

import gamelogic.*;

/**
 * Defines the user interface for Tic-Tac-Toe.
 */
public interface TicTacToeUI extends GameListener {

    /**
     * Starts the game using the selected interface.
     * @param game current game object
     * @param vsAI whether the computer is playing
     * @param ai computer opponent
     * @param aiPlaysAs mark used by the computer
     */
    void start(TicTacToeGame game, boolean vsAI,
               Opponent ai, TicTacToeGame.Mark aiPlaysAs);
}
