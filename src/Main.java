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


        Card card1 = new Card("Ace", "Hearts", 11);
        Card card2 = new Card("King", "Spades", 10);

        System.out.println(card1 + " | Value: " + card1.getValue());
        System.out.println(card2 + " | Value: " + card2.getValue());

        System.out.println("Is Ace: " + card1.isAce());
    }
}
