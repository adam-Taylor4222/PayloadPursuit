// COM498 Algorithms and Data Structures CW2
// Payload Pursuit Version D
// Student Name: Adam Taylor
// Student ID: B01022658

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // These objects retain player statistics and match
        // history throughout the current program execution.
        Leaderboard leaderboard = new Leaderboard();


        Game game = new Game(scanner, leaderboard);
        Simulation simulation = new Simulation(
                scanner, leaderboard, game);

        boolean running = true;

        while (running) {

            System.out.println("\nPayload Pursuit");

            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Run a Simulation");
            System.out.println("4. Compare Two Players");
            System.out.println("5. Search Player History");
            System.out.println("6. List Players with > X Match Wins");
            System.out.println("7. Exit");

            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    game.playMatch();
                    break;

                case "2":
                    leaderboard.displayLeaderboard();
                    break;

                case "3":
                    simulation.runSimulation();
                    break;

                case "4":

                    System.out.print("Enter first player name: ");
                    String name1 = scanner.nextLine().trim();

                    System.out.print("Enter second player name: ");
                    String name2 = scanner.nextLine().trim();

                    leaderboard.comparePlayers(name1, name2);
                    break;

                case "5":

                    System.out.print("Enter player name: ");
                    String name = scanner.nextLine().trim();

                    leaderboard.displayPlayerHistory(name);
                    break;

                case "6":

                    int minimumWins = getValidMinimumWins(scanner);

                    leaderboard.displayPlayersAboveWins(minimumWins);
                    break;

                case "7":

                    running = false;
                    System.out.println("Thank you for playing!");
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }
        }

        scanner.close();
    }

    // Validates the minimum win threshold before filtering.
    private static int getValidMinimumWins(Scanner scanner) {

        while (true) {

            System.out.print("Enter win threshold: ");

            String input = scanner.nextLine().trim();

            try {

                int minimumWins = Integer.parseInt(input);

                if (minimumWins >= 0) {

                    return minimumWins;
                }

                System.out.println("Enter a non-negative number.");

            } catch (NumberFormatException e) {

                System.out.println("Enter a valid whole number.");
            }
        }
    }
}