public class Leaderboard {

    private final PlayerList players = new PlayerList();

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
    // Temporary demonstration data until simulation is implemented.
    public void addSamplePlayers() {

        Player player1 = getOrCreatePlayer("Alex");
        Player player2 = getOrCreatePlayer("Jordan");
        Player player3 = getOrCreatePlayer("Sam");

        for (int i = 0; i < 3; i++) {

            player1.recordWin();
            player2.recordLoss();
        }

        for (int i = 0; i < 5; i++) {

            player3.recordWin();
            player1.recordLoss();
        }
    }
}
