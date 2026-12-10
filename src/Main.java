// COM498 Algorithms and Data Structures CW2
// Payload Pursuit Version D
// Student Name: Adam Taylor
// Student ID: B01022658

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // These objects are created outside the menu loop
        // so player statistics remain available between matches.
        Leaderboard leaderboard = new Leaderboard();

        // Temporary sample players for leaderboard testing.
        leaderboard.addSamplePlayers();

        Game game = new Game(scanner, leaderboard);

        boolean running = true;

        while (running) {

            System.out.println("Payload Pursuit");

            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("5. Search Player History");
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

                case "5":
                    System.out.print("Enter player name: ");

                    String name = scanner.nextLine().trim();

                    leaderboard.displayPlayerHistory(name);
                    break;

                case "7":
                    running = false;
                    System.out.println("Thank you for playing!");
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }
        }

        // Closes the scanner only when the application exits.
        scanner.close();
    }
}