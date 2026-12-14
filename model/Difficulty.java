package model;

/**
 * Difficulty level. Mole koto ms por por change hobe ar game koto second cholbe.
 */
public enum Difficulty {
    EASY("Easy", 1100, 30),
    MEDIUM("Medium", 800, 30),
    HARD("Hard", 500, 30);

    private final String label;
    private final int moleDelayMs;
    private final int gameSeconds;

    Difficulty(String label, int moleDelayMs, int gameSeconds) {
        this.label = label;
        this.moleDelayMs = moleDelayMs;
        this.gameSeconds = gameSeconds;
    }

    public int getMoleDelayMs() { return moleDelayMs; }

    public int getGameSeconds() { return gameSeconds; }

    @Override
    public String toString() { return label; }
}
