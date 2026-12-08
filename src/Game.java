import java.util.Scanner;
import java.util.Random;

public class Game {

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();

    public void playSingleRound() {

        Deck deck = new Deck();
        int target = RuleConfig.INITIAL_TARGET;

        System.out.println("\n _Player Setup_");

        String name1 = getValidName("Enter Player 1 name: ");
        String name2 = getValidName("Enter Player 2 name: ");

        // Prevents both players from using the same name.
        while (name1.equalsIgnoreCase(name2)) {

            System.out.println("Player names must be unique.");

            name2 = getValidName("Enter Player 2 name: ");
        }

        Player player1 = new Player(name1);
        Player player2 = new Player(name2);

        System.out.println("\nCurrent target: " + target);

        // Randomly chooses a player to take turn 1.
        if (random.nextBoolean()) {

            playTurn(player1, deck, target);
            playTurn(player2, deck, target);

        } else {

            playTurn(player2, deck, target);
            playTurn(player1, deck, target);
        }

        displayWinner(player1, player2);
    }

    // Reusable turn method shared by both players.
    private void playTurn(Player player, Deck deck, int target) {

        System.out.println("\n =" + player.getName() + "'s Turn =");

        int guess = getValidGuess(deck.getRemainingCards());
        int total = 0;

        System.out.println("\nCards drawn:");

        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();

            System.out.println(card + " Value: "
                    + card.getValue());

            total += card.getValue();
        }

        int score = Scoring.calculateScore(total, target);

        player.addScore(score);

        System.out.println("\nTarget: " + target);
        System.out.println("Total card value: " + total);
        System.out.println("Round score: " + score);

        if (total < target) {
            System.out.println("Result: Undershoot");
        } else if (total > target) {
            System.out.println("Result: Overshoot");
        } else {
            System.out.println("Result: Perfect Hit!");
        }
    }

    // Compares scores because the lowest score wins.
    private void displayWinner(Player player1, Player player2) {

        System.out.println("\n _Round Results_");

        System.out.println(player1.getName() + ": "
                + player1.getScore());

        System.out.println(player2.getName() + ": "
                + player2.getScore());

        if (player1.getScore() < player2.getScore()) {

            System.out.println("Winner: " + player1.getName());

        } else if (player2.getScore() < player1.getScore()) {

            System.out.println("Winner: " + player2.getName());

        } else {

            System.out.println("The round is a draw!");
        }
    }

    // Prevents empty player names.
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

        // Enforces a 26 card limit for players.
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
