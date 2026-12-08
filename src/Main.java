// COM498 Algorithms and Data Structures CW2
// Payload Pursuit Version D
// Student Name: Adam Taylor
// Student ID: B01022658

public class Main {

    public static void main(String[] args) {


        System.out.println("Payload Pursuit");


        // Display the rules to verify the configuration.
        System.out.println("Initial target: " + RuleConfig.INITIAL_TARGET);
        System.out.println("Rounds: " + RuleConfig.ROUNDS);
        System.out.println("Overshoot multiplier: " + RuleConfig.OVERSHOOT_MULTIPLIER);
        System.out.println("Perfect hit bonus: " + RuleConfig.PERFECT_HIT_BONUS);


        // Tests deck generation and drawing without replacement.
        Deck deck = new Deck();

        System.out.println(" _Deck Testing_");

        System.out.println("Initial deck size: "
                + deck.getRemainingCards());

        for (int i = 0; i < 5; i++) {

            Card card = deck.drawCard();

            System.out.println(card + " | Value: " + card.getValue());
        }

        System.out.println("Remaining cards: "
                + deck.getRemainingCards());
    }
}
