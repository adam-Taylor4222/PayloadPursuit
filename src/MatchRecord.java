public class MatchRecord {

    private final String player1Name;
    private final String player2Name;

    private final int player1Score;
    private final int player2Score;

    // Stores a snapshot of the completed match as an immutable object.
    public MatchRecord(String player1Name, String player2Name,
                       int player1Score, int player2Score) {

        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
    }

    public String getPlayer1Name() {
        return player1Name;
    }

    public String getPlayer2Name() {
        return player2Name;
    }

    public int getPlayer1Score() {
        return player1Score;
    }

    public int getPlayer2Score() {
        return player2Score;
    }

    // Determines the winner from the stored final scores.
    public String getWinner() {

        if (player1Score < player2Score) {
            return player1Name;

        } else if (player2Score < player1Score) {
            return player2Name;

        } else {
            return null;
        }
    }

    // Checks whether a particular player participated.
    public boolean containsPlayer(String name) {

        return player1Name.equalsIgnoreCase(name)
                || player2Name.equalsIgnoreCase(name);
    }
    //Checks reversible player order.
    public boolean isBetween(String name1, String name2) {

        return (player1Name.equalsIgnoreCase(name1)
                && player2Name.equalsIgnoreCase(name2))
                || (player1Name.equalsIgnoreCase(name2)
                && player2Name.equalsIgnoreCase(name1));
    }

    @Override
    public String toString() {

        String winner = getWinner();

        String result;

        if (winner == null) {
            result = "Draw";
        } else {
            result = "Winner: " + winner;
        }

        return player1Name + " (" + player1Score + ") vs "
                + player2Name + " (" + player2Score + ")"
                + " | " + result;
    }
}
