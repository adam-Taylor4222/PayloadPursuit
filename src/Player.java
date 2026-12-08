public class Player {

    private final String name;
    private int score;

    // Initialises a new player with a starting score of zero.
    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Adds the latest score to the player's total score.
    public void addScore(int score) {
        this.score += score;
    }

    // Resets the acore for new match
    public void resetScore() {
        score = 0;
    }
}
