import java.util.Scanner;
import java.util.Random;

public class Game {

    private final Scanner scanner;
    private final Leaderboard leaderboard;
    private final Random random = new Random();

    // Shares the input scanner and leaderboard across matches.
    public Game(Scanner scanner, Leaderboard leaderboard) {

        this.scanner = scanner;
        this.leaderboard = leaderboard;
    }

    public void playMatch() {

        int target = RuleConfig.INITIAL_TARGET;

        System.out.println("\n Player Setup");

        String name1 = getValidName("Enter Player 1 name: ");
        String name2 = getValidName("Enter Player 2 name: ");

        // Prevents duplicate player names within a match.
        while (name1.equalsIgnoreCase(name2)) {

            System.out.println("Player names must be unique.");

            name2 = getValidName("Enter Player 2 name: ");
        }

        // Retrieves existing statistics rather than creating duplicate players.
        Player player1 = leaderboard.getOrCreatePlayer(name1);
        Player player2 = leaderboard.getOrCreatePlayer(name2);

        // Reset match scores while retaining historical statistics.
        player1.resetScore();
        player2.resetScore();

        // Randomly selects the starting player for Round 1.
        boolean player1First = random.nextBoolean();

        for (int round = 1; round <= RuleConfig.ROUNDS; round++) {

            // A new deck is generated and shuffled each round.
            Deck deck = new Deck();


            System.out.println("Round " + round + " of " + RuleConfig.ROUNDS);
            System.out.println("Current target: " + target);


            int total1;
            int total2;

            if (player1First) {

                total1 = playTurn(player1, deck, target);
                total2 = playTurn(player2, deck, target);

            } else {

                total2 = playTurn(player2, deck, target);
                total1 = playTurn(player1, deck, target);
            }

            displayScores(player1, player2);

            // Adjusts the target ready for the following round.
            if (round < RuleConfig.ROUNDS) {

                int newTarget =
                        Scoring.adjustTarget(target, total1, total2);

                if (newTarget > target) {

                    System.out.println("Both players undershot.");
                    System.out.println("Target increased to: " + newTarget);

                } else if (newTarget < target) {

                    System.out.println("Both players overshot.");
                    System.out.println("Target decreased to: " + newTarget);

                } else {

                    System.out.println("Target remains unchanged.");
                }

                target = newTarget;
            }

            // Alternates the starting player for the next round.
            player1First = !player1First;
        }

        displayWinner(player1, player2);
    }

    // Returns the optimised hand total for target adjustment.
    private int playTurn(Player player, Deck deck, int target) {

        System.out.println("\n=" + player.getName() + "'s Turn =");

        int guess = getValidGuess(deck.getRemainingCards());

        int total = 0;
        int aceCount = 0;

        System.out.println("\nCards drawn:");

        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();

            System.out.println(card + " | Value: "
                    + card.getValue());

            total += card.getValue();

            // Counts Aces to determine alternative totals.
            if (card.isAce()) {
                aceCount++;
            }
        }

        int originalTotal = total;

        // Optimises the hand without modifying individual card objects.
        total = Scoring.optimiseAces(total, aceCount, target);

        if (total != originalTotal) {

            int acesReduced = (originalTotal - total) / 10;

            System.out.println("\nAce optimisation applied.");
            System.out.println("Aces reduced: " + acesReduced);
            System.out.println("Original total: " + originalTotal);
            System.out.println("Optimised total: " + total);
        }

        int score = Scoring.calculateScore(total, target);

        player.addScore(score);

        System.out.println("\nTarget: " + target);
        System.out.println("Total card value: " + total);
        System.out.println("Round score: " + score);
        System.out.println("Cumulative score: " + player.getScore());

        if (total < target) {

            System.out.println("Result: Undershoot");

        } else if (total > target) {

            System.out.println("Result: Overshoot");

        } else {

            System.out.println("Result: Perfect Hit!");
        }

        return total;
    }

    private void displayScores(Player player1, Player player2) {

        System.out.println("\n _Current Match Scores_");

        System.out.println(player1.getName() + ": "
                + player1.getScore());

        System.out.println(player2.getName() + ": "
                + player2.getScore());
    }

    // Records the match result and displays the overall winner.
    private void displayWinner(Player player1, Player player2) {

        System.out.println("Match Results");

        System.out.println(player1.getName() + ": "
                + player1.getScore());

        System.out.println(player2.getName() + ": "
                + player2.getScore());

        if (player1.getScore() < player2.getScore()) {

            player1.recordWin();
            player2.recordLoss();

            System.out.println("Winner: " + player1.getName());

        } else if (player2.getScore() < player1.getScore()) {

            player2.recordWin();
            player1.recordLoss();

            System.out.println("Winner: " + player2.getName());

        } else {

            player1.recordDraw();
            player2.recordDraw();

            System.out.println("The match is a draw!");
        }
        // Saves the completed match to the shared match history.
        leaderboard.recordMatch(player1, player2);
    }



    private String getValidName(String prompt) {

        while (true) {

            System.out.print(prompt);

            String name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    private int getValidGuess(int remainingCards) {

        // Enforces the maximum of 26 cards per player.
        int maxGuess = Math.min(
                RuleConfig.MAX_CARD_GUESS, remainingCards);

        while (true) {

            System.out.print("How many cards would you like to draw? ");

            String input = scanner.nextLine().trim();

            try {

                int guess = Integer.parseInt(input);

                if (guess >= 1 && guess <= maxGuess) {
                    return guess;
                }

                System.out.println("Enter a number between 1 and "
                        + maxGuess + ".");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }
}
