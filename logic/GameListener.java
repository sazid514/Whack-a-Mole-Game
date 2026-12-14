package logic;

/**
 * UI ke jananor jonno: game-er state change holei ei method call hobe.
 */
public interface GameListener {
    void onStateChanged();

    void onGameOver(int finalScore);
}
