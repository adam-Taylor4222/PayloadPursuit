import java.util.Random;
import java.util.Scanner;

public class Simulation {

    private final Scanner scanner;
    private final Leaderboard leaderboard;
    private final Game game;

    private final Random random = new Random();

    public Simulation(Scanner scanner, Leaderboard leaderboard,
                      Game game) {

        this.scanner = scanner;
        this.leaderboard = leaderboard;
        this.game = game;
    }

    public void runSimulation() {

        System.out.println("\nSimulation Mode");

        int matchCount = getValidMatchCount();
        boolean detailed = getOutputMode();

        int draws = 0;

        System.out.println("\nRunning " + matchCount
                + " simulated matches...");

        // Records the starting time before executing simulated matches.
        long startTime = System.nanoTime();

        for (int i = 0; i < matchCount; i++) {

            int bot1Number =
                    random.nextInt(RuleConfig.BOT_COUNT) + 1;

            int bot2Number =
                    random.nextInt(RuleConfig.BOT_COUNT) + 1;

            // Prevents a bot from playing against itself.
            while (bot1Number == bot2Number) {

                bot2Number =
                        random.nextInt(RuleConfig.BOT_COUNT) + 1;
            }

            Player bot1 = leaderboard.getOrCreatePlayer(
                    "BotPlayer" + bot1Number);

            Player bot2 = leaderboard.getOrCreatePlayer(
                    "BotPlayer" + bot2Number);

            if (detailed) {

                System.out.println("\nSimulation Match " + (i + 1));
            }

            // Reuses the shared match engine instead of
            // duplicating the game rules in this class.
            game.runMatch(bot1, bot2, true, detailed);

            if (bot1.getScore() == bot2.getScore()) {
                draws++;
            }
        }

        // Calculates the elapsed simulation time.
        long endTime = System.nanoTime();

        long elapsedTime = endTime - startTime;

        double elapsedSeconds = elapsedTime / 1_000_000_000.0;

        // Calculates simulation throughput in matches per second.
        double matchesPerSecond = 0;

        if (elapsedSeconds > 0) {
            matchesPerSecond = matchCount / elapsedSeconds;
        }

        System.out.println("\nSimulation Complete");

        System.out.println("Matches simulated: " + matchCount);

        System.out.println("Rounds completed: "
                + (long) matchCount * RuleConfig.ROUNDS);

        System.out.println("Decisive matches: "
                + (matchCount - draws));

        System.out.println("Draws: " + draws);

        System.out.printf("Execution time: %.6f seconds%n",
                elapsedSeconds);

        System.out.printf("Matches per second: %.2f%n",
                matchesPerSecond);

        System.out.println("Leaderboard and match history updated.");
    }

    // Validates the requested number of simulation matches.
    private int getValidMatchCount() {

        while (true) {

            System.out.print("Enter number of matches to simulate: ");

            String input = scanner.nextLine().trim();

            try {

                int count = Integer.parseInt(input);

                if (count > 0) {
                    return count;
                }

                System.out.println("Enter a number greater than zero.");

            } catch (NumberFormatException e) {

                System.out.println("Enter a valid whole number.");
            }
        }
    }

    // Allows the user to control console output.
    private boolean getOutputMode() {

        while (true) {

            System.out.println("\nSelect Output Mode");
            System.out.println("1. Detailed Output");
            System.out.println("2. Summary Only");

            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {

                return true;

            } else if (choice.equals("2")) {

                return false;

            } else {

                System.out.println("Invalid output mode.");
            }
        }
    }
}
