import java.util.Scanner;

public class Game {

    private final Scanner scanner = new Scanner(System.in);

    public void playSingleRound() {

        Deck deck = new Deck();

        int target = RuleConfig.INITIAL_TARGET;
        int total = 0;

        System.out.println("\n _Payload Pursuit_");
        System.out.println("Current target: " + target);

        int guess = getValidGuess(deck.getRemainingCards());

        System.out.println("\nCards drawn:");

        // Draw chosen number of card and return value
        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();

            System.out.println(card + " | Value: "
                    + card.getValue());

            total += card.getValue();
        }

        // Calculate the score
        int score = Scoring.calculateScore(total, target);

        System.out.println("\n _Round Results_");
        System.out.println("Target: " + target);
        System.out.println("Cards drawn: " + guess);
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

    // Validates the players guess to only positive integers below the number of remaining cards
    private int getValidGuess(int remainingCards) {

        while (true) {

            System.out.print("How many cards would you like to draw? ");

            if (scanner.hasNextInt()) {

                int guess = scanner.nextInt();

                if (guess >= 1 && guess <= remainingCards) {
                    return guess;
                }

                System.out.println("Enter a number between 1 and "
                        + remainingCards + ".");

            } else {

                System.out.println("Invalid input. Enter a whole number.");

                scanner.next();
            }
        }
    }
}
