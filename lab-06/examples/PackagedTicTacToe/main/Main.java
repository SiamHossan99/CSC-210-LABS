package main;

import gamelogic.*;
import userinterface.*;

/**
 * Starts the Tic-Tac-Toe application.
 * Supports command-line and graphical interfaces.
 */
public class Main {

    /**
     * Creates the game and starts the selected interface.
     * @param args command-line options
     */
    public static void main(String[] args) {
        boolean useSwing = argsContain(args, "--swing");
        boolean useCLI = argsContain(args, "--cli") || !useSwing;
        boolean vsAI = argsContain(args, "--ai");
        boolean aiFirst = argsContain(args, "--ai-first");

        TicTacToeGame game = new TicTacToeGame();
        Opponent ai = new MinimaxOpponent();

        TicTacToeGame.Mark aiAs = aiFirst
                ? TicTacToeGame.Mark.X
                : TicTacToeGame.Mark.O;

        if (useSwing) {
            TicTacToeUI ui = new SwingUI();
            ui.start(game, vsAI, ai, aiAs);
        } else if (useCLI) {
            TicTacToeUI ui = new CLIUI();
            ui.start(game, vsAI, ai, aiAs);
        }
    }

    /**
     * Checks whether an option was provided.
     * @param args command-line arguments
     * @param flag option to search for
     * @return true if the option exists
     */
    private static boolean argsContain(String[] args, String flag) {
        if (args == null) return false;
        for (String a : args) {
            if (flag.equalsIgnoreCase(a)) return true;
        }
        return false;
    }
}
