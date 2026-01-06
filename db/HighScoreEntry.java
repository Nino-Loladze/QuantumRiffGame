package db;

public class HighScoreEntry {
    private String playerName;
    private int levelsSolved;
    private double timeElapsed;

    public HighScoreEntry(String playerName, int levelsSolved, double timeElapsed) {
        this.playerName = playerName;
        this.levelsSolved = levelsSolved;
        this.timeElapsed = timeElapsed;
    }

    public String getPlayerName() { return playerName; }
    public int getLevelsSolved() { return levelsSolved; }
    public double getTimeElapsed() { return timeElapsed; }

    @Override
    public String toString() {
        return String.format("%s - Levels: %d - Time: %.2f s",
                playerName, levelsSolved, timeElapsed);
    }
}