public class Card {

    // Private attributes
    private final String rank;
    private final String suit;
    private final int value;

    // Constructor used to define each card
    public Card(String rank, String suit, int value) {
        this.rank = rank;
        this.suit = suit;
        this.value = value;
    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    // Identifies Aces
    public boolean isAce() {
        return rank.equals("Ace");
    }

    // Produces card type
    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}