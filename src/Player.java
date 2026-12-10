public class Player {

    private final String name;

    private int score;
    private int matchesPlayed;
    private int wins;
    private int losses;
    private int draws;

    public Player(String name) {

        this.name = name;
        this.score = 0;
        this.matchesPlayed = 0;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
    }

    public String getName() {
        return name;
    }

    // Identifies simulated players using the reserved bot naming format.
    public boolean isBot() {

        for (int i = 1; i <= RuleConfig.BOT_COUNT; i++) {

            if (name.equalsIgnoreCase("BotPlayer" + i)) {
                return true;
            }
        }

        return false;
    }

    public int getScore() {
        return score;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getDraws() {
        return draws;
    }

    public void addScore(int score) {
        this.score += score;
    }

    // Resets the current match score without deleting player stats
    public void resetScore() {
        score = 0;
    }

    public void recordWin() {

        wins++;
        matchesPlayed++;
    }

    public void recordLoss() {

        losses++;
        matchesPlayed++;
    }

    public void recordDraw() {

        draws++;
        matchesPlayed++;
    }

    // Prevents division by zero for players who haven't played.
    public double getWinPercentage() {

        if (matchesPlayed == 0) {
            return 0.0;
        }

        return (double) wins / matchesPlayed * 100;
    }
}
