package gamelogic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Manages the board, player turns and rules of Tic-Tac-Toe.
 */
public class TicTacToeGame {

    /** Represents the possible marks on the board. */
    public enum Mark {
        /** First player's mark. */
        X,
        /** Second player's mark. */
        O,
        /** An unoccupied position. */
        EMPTY
    }

    private final Mark[] board = new Mark[9];
    private Mark current = Mark.X;
    private boolean gameOver = false;
    private Mark winner = Mark.EMPTY;
    private final List<GameListener> listeners = new ArrayList<>();

    /** Creates a new game. */
    public TicTacToeGame() {
        reset();
    }

    /** Clears the board and starts a new game. */
    public void reset() {
        Arrays.fill(board, Mark.EMPTY);
        current = Mark.X;
        winner = Mark.EMPTY;
        gameOver = false;
        fireReset(current);
    }

    /**
     * Returns a copy of the board.
     * @return current board marks
     */
    public Mark[] getBoard() {
        return board.clone();
    }

    /**
     * Gets the current player.
     * @return current player's mark
     */
    public Mark getCurrent() {
        return current;
    }

    /**
     * Checks whether the game has ended.
     * @return true if the game is over
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Gets the winning player.
     * @return winner or EMPTY if there is no winner
     */
    public Mark getWinner() {
        return winner;
    }

    /**
     * Attempts to place a mark on the board.
     * @param index board position from 0 to 8
     * @return true if the move is accepted
     */
    public boolean play(int index) {
        if (gameOver || index < 0 || index > 8
                || board[index] != Mark.EMPTY) return false;

        board[index] = current;
        fireMove(index, current);

        Mark w = computeWinner();

        if (w != Mark.EMPTY) {
            winner = w;
            gameOver = true;
            fireGameOver(winner);
        } else if (isFull()) {
            gameOver = true;
            winner = Mark.EMPTY;
            fireGameOver(Mark.EMPTY);
        } else {
            current = current == Mark.X ? Mark.O : Mark.X;
        }

        return true;
    }

    /**
     * Finds all available board positions.
     * @return list of legal moves
     */
    public List<Integer> legalMoves() {
        List<Integer> moves = new ArrayList<>();

        if (gameOver) return moves;

        for (int i = 0; i < 9; i++) {
            if (board[i] == Mark.EMPTY) moves.add(i);
        }

        return moves;
    }

    /**
     * Registers a game listener.
     * @param l listener to add
     */
    public void addListener(GameListener l) {
        listeners.add(Objects.requireNonNull(l));
    }

    /**
     * Removes a game listener.
     * @param l listener to remove
     */
    public void removeListener(GameListener l) {
        listeners.remove(l);
    }

    /**
     * Notifies listeners of a move.
     * @param idx board position
     * @param who player who moved
     */
    private void fireMove(int idx, Mark who) {
        for (GameListener l : listeners) l.onMove(idx, who);
    }

    /**
     * Notifies listeners that the game ended.
     * @param winner winning mark
     */
    private void fireGameOver(Mark winner) {
        for (GameListener l : listeners) l.onGameOver(winner);
    }

    /**
     * Notifies listeners of a new game.
     * @param starting starting player
     */
    private void fireReset(Mark starting) {
        for (GameListener l : listeners) l.onReset(starting);
    }

    /**
     * Checks whether all positions are occupied.
     * @return true if the board is full
     */
    private boolean isFull() {
        for (Mark m : board) {
            if (m == Mark.EMPTY) return false;
        }
        return true;
    }

    private static final int[][] LINES = {
        {0,1,2}, {3,4,5}, {6,7,8},
        {0,3,6}, {1,4,7}, {2,5,8},
        {0,4,8}, {2,4,6}
    };

    /**
     * Checks all possible winning combinations.
     * @return winning mark or EMPTY
     */
    private Mark computeWinner() {
        for (int[] line : LINES) {
            Mark a = board[line[0]];
            Mark b = board[line[1]];
            Mark c = board[line[2]];

            if (a != Mark.EMPTY && a == b && b == c) {
                return a;
            }
        }

        return Mark.EMPTY;
    }
}
