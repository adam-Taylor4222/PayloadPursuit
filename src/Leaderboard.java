public class Leaderboard {

    // Stores registered players and their overall statistics.
    private final PlayerList players = new PlayerList();

    // Stores individual completed match records.
    private final MatchHistory matchHistory = new MatchHistory();

    // Uses linear search to locate an existing player by name.
    public Player findPlayer(String name) {

        for (int i = 0; i < players.size(); i++) {

            Player player = players.get(i);

            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }

        return null;
    }

    // Retrieves an existing player or creates a new one
    // if their name is not already registered.
    public Player getOrCreatePlayer(String name) {

        Player player = findPlayer(name);

        if (player != null) {
            return player;
        }

        player = new Player(name);
        players.add(player);

        return player;
    }

    public void displayLeaderboard() {

        if (players.size() == 0) {

            System.out.println("No players registered.");
            return;
        }

        // Sort a copy to preserve the original PlayerList.
        Player[] sortedPlayers = players.toArray();

        mergeSort(sortedPlayers, 0, sortedPlayers.length - 1);

        System.out.println("\n_Leaderboard_");

        System.out.printf("%-6s %-20s %-10s %-10s%n",
                "Rank", "Player", "Wins", "Matches");

        for (int i = 0; i < sortedPlayers.length; i++) {

            Player player = sortedPlayers[i];

            System.out.printf("%-6d %-20s %-10d %-10d%n",
                    i + 1,
                    player.getName(),
                    player.getWins(),
                    player.getMatchesPlayed());
        }
    }

    public void displayPlayerHistory(String name) {

        Player player = findPlayer(name);

        if (player == null) {

            System.out.println("Player not found.");
            return;
        }

        System.out.println("\n Player History");

        System.out.println("Name: " + player.getName());
        System.out.println("Matches played: " + player.getMatchesPlayed());
        System.out.println("Wins: " + player.getWins());
        System.out.println("Losses: " + player.getLosses());
        System.out.println("Draws: " + player.getDraws());

        System.out.printf("Win percentage: %.2f%%%n",
                player.getWinPercentage());
        System.out.println("\nPrevious Matches:");

        boolean found = false;

// Linear search identifies every match involving this player.
        for (int i = 0; i < matchHistory.size(); i++) {

            MatchRecord record = matchHistory.get(i);

            if (record.containsPlayer(player.getName())) {

                System.out.println(record);
                found = true;
            }
        }

        if (!found) {

            System.out.println("No detailed match records available.");
        }
        // Displays additional statistics calculated from match history.
        displayPlayerPerformance(player.getName());
    }

    // Merge sort was chosen because it guarantees O(n log n)time complexity,
    // making it more scalable.
    private void mergeSort(Player[] array, int left, int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSort(array, left, middle);
            mergeSort(array, middle + 1, right);

            merge(array, left, middle, right);
        }
    }

    // Combines the two sorted sections into one sorted section.
    private void merge(Player[] array, int left,
                       int middle, int right) {

        Player[] temp = new Player[right - left + 1];

        int i = left;
        int j = middle + 1;
        int k = 0;

        // Compare both sections and prioritise higher win count.
        while (i <= middle && j <= right) {

            if (array[i].getWins() >= array[j].getWins()) {

                temp[k] = array[i];
                i++;

            } else {

                temp[k] = array[j];
                j++;
            }

            k++;
        }

        // Copy any remaining players from the left section.
        while (i <= middle) {

            temp[k] = array[i];
            i++;
            k++;
        }

        // Copy any remaining players from the right section.
        while (j <= right) {

            temp[k] = array[j];
            j++;
            k++;
        }

        // Copy the sorted section back into the original array.
        for (int index = 0; index < temp.length; index++) {

            array[left + index] = temp[index];
        }
    }


    // Captures the final scores before they are reset
    // at the beginning of another match.
    public void recordMatch(Player player1, Player player2) {

        MatchRecord record = new MatchRecord(
                player1.getName(),
                player2.getName(),
                player1.getScore(),
                player2.getScore()
        );

        matchHistory.add(record);
    }
    public void comparePlayers(String name1, String name2) {

        Player player1 = findPlayer(name1);
        Player player2 = findPlayer(name2);

        if (player1 == null || player2 == null) {

            System.out.println("One or both players were not found.");
            return;
        }

        if (player1 == player2) {

            System.out.println("Please select two different players.");
            return;
        }

        System.out.println("\nPlayer Comparison");

        System.out.printf("%-20s %-15s %-15s%n",
                "Statistic",
                player1.getName(),
                player2.getName());

        System.out.printf("%-20s %-15d %-15d%n",
                "Matches Played",
                player1.getMatchesPlayed(),
                player2.getMatchesPlayed());

        System.out.printf("%-20s %-15d %-15d%n",
                "Wins",
                player1.getWins(),
                player2.getWins());

        System.out.printf("%-20s %-15d %-15d%n",
                "Losses",
                player1.getLosses(),
                player2.getLosses());

        System.out.printf("%-20s %-15d %-15d%n",
                "Draws",
                player1.getDraws(),
                player2.getDraws());

        System.out.printf("%-20s %-15.2f %-15.2f%n",
                "Win Percentage (%)",
                player1.getWinPercentage(),
                player2.getWinPercentage());

        displayHeadToHead(player1, player2);
    }
    // Calculates statistics from matches involving both players.
    private void displayHeadToHead(Player player1, Player player2) {

        int player1Wins = 0;
        int player2Wins = 0;
        int draws = 0;

        System.out.println("\n Head-2-Head");

        for (int i = 0; i < matchHistory.size(); i++) {

            MatchRecord record = matchHistory.get(i);

            if (record.isBetween(player1.getName(),
                    player2.getName())) {

                System.out.println(record);

                String winner = record.getWinner();

                if (winner == null) {

                    draws++;

                } else if (winner.equalsIgnoreCase(
                        player1.getName())) {

                    player1Wins++;

                } else {

                    player2Wins++;
                }
            }
        }

        int totalMatches = player1Wins + player2Wins + draws;

        if (totalMatches == 0) {

            System.out.println("These players have no recorded matches.");
            return;
        }

        System.out.println("\nMatches against each other: "
                + totalMatches);

        System.out.println(player1.getName() + " wins: "
                + player1Wins);

        System.out.println(player2.getName() + " wins: "
                + player2Wins);

        System.out.println("Draws: " + draws);
    }
    public void displayPlayersAboveWins(int minimumWins) {

        Player[] sortedPlayers = players.toArray();

        // Reuses merge sort so filtered results remain
        // ordered from the highest to lowest win count.
        mergeSort(sortedPlayers, 0, sortedPlayers.length - 1);

        System.out.println("\n Players With More Than "
                + minimumWins + " Wins");

        boolean found = false;

        for (int i = 0; i < sortedPlayers.length; i++) {

            Player player = sortedPlayers[i];

            if (player.getWins() > minimumWins) {

                System.out.println(player.getName()
                        + " | Wins: " + player.getWins());

                found = true;
            }
        }

        if (!found) {

            System.out.println("No players meet this requirement.");
        }
    }
    //Calculates player performance statistics using historical
    // match records rather than storing duplicate information.
    //A single linear traversal is used to calculate the lowest,
    // highest, average and most recent match scores
    //This provides O(n) time complexity and O(1) auxiliary
    // space complexity, where n is the total number of matches.
    public void displayPlayerPerformance(String name) {

        int bestScore = Integer.MAX_VALUE;
        int worstScore = Integer.MIN_VALUE;

        long totalScore = 0;

        int matchCount = 0;
        int recentScore = 0;

        for (int i = 0; i < matchHistory.size(); i++) {

            MatchRecord record = matchHistory.get(i);

            int score;

            // Retrieves the correct score regardless of player order.
            if (record.getPlayer1Name().equalsIgnoreCase(name)) {

                score = record.getPlayer1Score();

            } else if (record.getPlayer2Name().equalsIgnoreCase(name)) {

                score = record.getPlayer2Score();

            } else {

                continue;
            }

            // A lower score represents better performance.
            if (score < bestScore) {
                bestScore = score;
            }

            if (score > worstScore) {
                worstScore = score;
            }

            totalScore += score;
            matchCount++;
            recentScore = score;
        }

        // Prevents division by zero when no matches exist.
        if (matchCount == 0) {

            System.out.println("No performance data available.");
            return;
        }

        double averageScore = (double) totalScore / matchCount;

        System.out.println("\nPlayer Performance");

        System.out.println("Personal best score: " + bestScore);

        System.out.println("Highest match score: " + worstScore);

        System.out.printf("Average match score: %.2f%n",
                averageScore);

        System.out.println("Most recent score: " + recentScore);
    }
}
