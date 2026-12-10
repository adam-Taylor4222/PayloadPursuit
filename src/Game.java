import java.util.Scanner;
import java.util.Random;

public class Game {

    private final Scanner scanner;
    private final Leaderboard leaderboard;
    private final Random random = new Random();

    public Game(Scanner scanner, Leaderboard leaderboard) {

        this.scanner = scanner;
        this.leaderboard = leaderboard;
    }

    public void playMatch() {

        System.out.println("\nSelect Match Type");
        System.out.println("1. Human vs Human");
        System.out.println("2. Human vs Bot");

        String choice;

        while (true) {

            System.out.print("Select an option: ");
            choice = scanner.nextLine().trim();

            if (choice.equals("1") || choice.equals("2")) {
                break;
            }

            System.out.println("Invalid match type.");
        }

        String name1 = getValidHumanName("Enter Player 1 name: ");
        String name2;

        if (choice.equals("1")) {

            name2 = getValidHumanName("Enter Player 2 name: ");

            while (name1.equalsIgnoreCase(name2)) {

                System.out.println("Player names must be unique.");

                name2 = getValidHumanName("Enter Player 2 name: ");
            }

        } else {

            name2 = "BotPlayer"
                    + (random.nextInt(RuleConfig.BOT_COUNT) + 1);

            System.out.println("Your opponent is: " + name2);
        }

        Player player1 = leaderboard.getOrCreatePlayer(name1);
        Player player2 = leaderboard.getOrCreatePlayer(name2);

        runMatch(player1, player2, false, true);
    }

    //Shared match engine used by normal gameplay and simulation.
     //This avoids duplicating the core game rules and ensures
     //that scoring, Ace optimisation and target adjustment
     // remain consistent across all game modes.
     // The simulation flag controls the guessing strategy,
     //while the detailed flag controls console output.
    public void runMatch(Player player1, Player player2,
                         boolean simulation, boolean detailed) {

        player1.resetScore();
        player2.resetScore();

        int target = RuleConfig.INITIAL_TARGET;

        boolean player1First = random.nextBoolean();

        if (detailed) {

            System.out.println("\n" + player1.getName()
                    + " vs " + player2.getName());
        }

        for (int round = 1; round <= RuleConfig.ROUNDS; round++) {

            // Each round begins with a fresh shuffled deck.
            Deck deck = new Deck();

            if (detailed) {

                System.out.println("\nRound " + round
                        + " of " + RuleConfig.ROUNDS);

                System.out.println("Current target: " + target);
            }

            Player firstPlayer;
            Player secondPlayer;

            if (player1First) {

                firstPlayer = player1;
                secondPlayer = player2;

            } else {

                firstPlayer = player2;
                secondPlayer = player1;
            }

            int firstGuess = chooseGuess(
                    firstPlayer,
                    deck,
                    target,
                    simulation,
                    true,
                    0
            );

            int firstTotal = playTurn(
                    firstPlayer,
                    deck,
                    target,
                    firstGuess,
                    detailed
            );

            int secondGuess = chooseGuess(
                    secondPlayer,
                    deck,
                    target,
                    simulation,
                    false,
                    firstGuess
            );

            int secondTotal = playTurn(
                    secondPlayer,
                    deck,
                    target,
                    secondGuess,
                    detailed
            );

            if (detailed) {
                displayScores(player1, player2);
            }

            if (round < RuleConfig.ROUNDS) {

                int newTarget = Scoring.adjustTarget(
                        target,
                        firstTotal,
                        secondTotal
                );

                if (detailed) {

                    if (newTarget > target) {

                        System.out.println("Both players undershot.");
                        System.out.println("Target increased to: "
                                + newTarget);

                    } else if (newTarget < target) {

                        System.out.println("Both players overshot.");
                        System.out.println("Target decreased to: "
                                + newTarget);

                    } else {

                        System.out.println("Target remains unchanged.");
                    }
                }

                target = newTarget;
            }

            // Alternates the starting player every round.
            player1First = !player1First;
        }

        recordResult(player1, player2, detailed);
    }

    //Selects the appropriate guessing strategy depending
    // on whether the match involves humans or simulation.
    private int chooseGuess(Player player, Deck deck,
                            int target, boolean simulation,
                            boolean goingFirst, int previousGuess) {

        int maxGuess = Math.min(
                RuleConfig.MAX_CARD_GUESS,
                deck.getRemainingCards()
        );

        int guess;

        if (simulation) {

            // Mandatory Variant D simulation behaviour.
            if (goingFirst) {

                guess = random.nextInt(
                        RuleConfig.BOT_MAX_GUESS
                                - RuleConfig.BOT_MIN_GUESS + 1
                ) + RuleConfig.BOT_MIN_GUESS;

            } else {

                guess = previousGuess
                        + RuleConfig.BOT_SECOND_PLAYER_OFFSET;
            }

        } else if (player.isBot()) {

            guess = calculateIntelligentGuess(target);

        } else {

            System.out.println("\n" + player.getName() + "'s Turn");

            return getValidGuess(deck.getRemainingCards());
        }

        // Ensures all automated guesses remain within legal limits.
        return Math.max(1, Math.min(guess, maxGuess));
    }

    //Intelligent bot strategy for human versus bot matches.
    // The target is divided by the average card value to
    //estimate the number of cards needed to reach it.
    // This heuristic allows the bot to adapt as the target
    // changes rather than relying entirely on random guesses.
    // However, it cannot guarantee an optimal result because
    // the actual card order is unknown.
    public static int calculateIntelligentGuess(int target) {

        int guess = (int) Math.round(
                target / RuleConfig.AVERAGE_CARD_VALUE
        );

        return Math.max(1,
                Math.min(guess, RuleConfig.MAX_CARD_GUESS));
    }

    // Shared card drawing and scoring logic for humans and bots.
    private int playTurn(Player player, Deck deck,
                         int target, int guess, boolean detailed) {

        int total = 0;
        int aceCount = 0;

        if (detailed) {

            System.out.println("\n" + player.getName()
                    + " draws " + guess + " cards.");

            System.out.println("Cards drawn:");
        }

        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();

            total += card.getValue();

            if (card.isAce()) {
                aceCount++;
            }

            if (detailed) {

                System.out.println(card + " | Value: "
                        + card.getValue());
            }
        }

        int originalTotal = total;

        total = Scoring.optimiseAces(total, aceCount, target);

        if (detailed && total != originalTotal) {

            System.out.println("Ace optimisation applied.");
            System.out.println("Aces reduced: "
                    + (originalTotal - total) / 10);

            System.out.println("Original total: " + originalTotal);
            System.out.println("Optimised total: " + total);
        }

        int score = Scoring.calculateScore(total, target);

        player.addScore(score);

        if (detailed) {

            System.out.println("Target: " + target);
            System.out.println("Total card value: " + total);
            System.out.println("Round score: " + score);
            System.out.println("Cumulative score: "
                    + player.getScore());

            if (total < target) {

                System.out.println("Result: Undershoot");

            } else if (total > target) {

                System.out.println("Result: Overshoot");

            } else {

                System.out.println("Result: Perfect Hit!");
            }
        }

        return total;
    }

    private void displayScores(Player player1, Player player2) {

        System.out.println("\nCurrent Match Scores");

        System.out.println(player1.getName() + ": "
                + player1.getScore());

        System.out.println(player2.getName() + ": "
                + player2.getScore());
    }

    //Updates statistics and match history in both normal and simulated matches,
    // regardless of output mode.
    private void recordResult(Player player1, Player player2,
                              boolean detailed) {

        if (detailed) {

            System.out.println("\nMatch Results");

            System.out.println(player1.getName() + ": "
                    + player1.getScore());

            System.out.println(player2.getName() + ": "
                    + player2.getScore());
        }

        if (player1.getScore() < player2.getScore()) {

            player1.recordWin();
            player2.recordLoss();

            if (detailed) {
                System.out.println("Winner: " + player1.getName());
            }

        } else if (player2.getScore() < player1.getScore()) {

            player2.recordWin();
            player1.recordLoss();

            if (detailed) {
                System.out.println("Winner: " + player2.getName());
            }

        } else {

            player1.recordDraw();
            player2.recordDraw();

            if (detailed) {
                System.out.println("The match is a draw!");
            }
        }

        leaderboard.recordMatch(player1, player2);
    }

    // Prevents empty names and reserves bot names for simulation.
    private String getValidHumanName(String prompt) {

        while (true) {

            System.out.print(prompt);

            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Name cannot be empty.");

            } else if (new Player(name).isBot()) {

                System.out.println("This name is reserved for bots.");

            } else {

                return name;
            }
        }
    }

    private int getValidGuess(int remainingCards) {

        int maxGuess = Math.min(
                RuleConfig.MAX_CARD_GUESS,
                remainingCards
        );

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
