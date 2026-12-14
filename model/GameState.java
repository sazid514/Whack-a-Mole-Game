package model;

/**
 * Game-er current obostha: score, time, kon hole-e mole ache.
 */
public class GameState {
    public static final int NO_MOLE = -1;

    private int score;
    private int timeLeft;
    private int activeHole = NO_MOLE;
    private boolean running;

    public void reset(int seconds) {
        score = 0;
        timeLeft = seconds;
        activeHole = NO_MOLE;
        running = true;
    }

    public void addScore(int points) { score += points; }

    public void decrementTime() { timeLeft--; }

    public int getScore() { return score; }

    public int getTimeLeft() { return timeLeft; }

    public int getActiveHole() { return activeHole; }

    public void setActiveHole(int activeHole) { this.activeHole = activeHole; }

    public boolean isRunning() { return running; }

    public void setRunning(boolean running) { this.running = running; }
}
