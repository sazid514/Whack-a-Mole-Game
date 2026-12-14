package logic;

import model.Difficulty;
import model.GameState;
import util.Constants;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

/**
 * Game-er main logic: Random diye mole ber kora, Timer diye time/mole control kora.
 */
public class GameEngine {
    private final GameState state = new GameState();
    private final Random random = new Random();
    private final Timer gameTimer;   // Proti 1 second-e time kombe
    private final Timer moleTimer;   // difficulty onujayi mole change korbe

    private Difficulty difficulty = Difficulty.EASY;
    private GameListener listener;

    public GameEngine() {
        gameTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onSecondPassed();
            }
        });

        moleTimer = new Timer(difficulty.getMoleDelayMs(), new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRandomMole();
            }
        });
    }

    public void setListener(GameListener listener) { this.listener = listener; }

    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    public GameState getState() { return state; }

    public void start() {
        state.reset(difficulty.getGameSeconds());
        moleTimer.setDelay(difficulty.getMoleDelayMs());
        showRandomMole();
        gameTimer.restart();
        moleTimer.restart();
        fireStateChanged();
    }

    /** Click kora hole-e mole thakle true return kore. */
    public boolean hit(int hole) {
        if (!state.isRunning() || hole != state.getActiveHole()) {
            return false;
        }
        state.addScore(Constants.POINTS_PER_HIT);
        state.setActiveHole(GameState.NO_MOLE);
        moleTimer.restart(); // porer mole-er jonno abar delay shuru
        fireStateChanged();
        return true;
    }

    private void showRandomMole() {
        int next;
        do {
            next = random.nextInt(Constants.HOLE_COUNT);
        } while (next == state.getActiveHole());
        state.setActiveHole(next);
        fireStateChanged();
    }

    private void onSecondPassed() {
        state.decrementTime();
        if (state.getTimeLeft() <= 0) {
            endGame();
        } else {
            fireStateChanged();
        }
    }

    private void endGame() {
        gameTimer.stop();
        moleTimer.stop();
        state.setRunning(false);
        state.setActiveHole(GameState.NO_MOLE);
        fireStateChanged();
        if (listener != null) {
            listener.onGameOver(state.getScore());
        }
    }

    private void fireStateChanged() {
        if (listener != null) {
            listener.onStateChanged();
        }
    }
}
