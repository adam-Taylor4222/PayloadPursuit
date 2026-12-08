import java.util.Random;

public class Deck {

    // Use a fixed sized array for 52 card deck
    private final Card[] cards = new Card[52];

    private int nextCard;
    private final Random random = new Random();

    public Deck() {
        initialiseDeck();
        shuffle();
    }

    // Generates the 52 unique cards
    private void initialiseDeck() {

        String[] suits = {
                "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
                "2", "3", "4", "5", "6", "7", "8",
                "9", "10", "Jack", "Queen", "King", "Ace"
        };

        int index = 0;

        for (String suit : suits) {
            for (String rank : ranks) {

                int value;

                // Assign values according to the game rules.
                if (rank.equals("Ace")) {
                    value = 11;
                } else if (rank.equals("Jack")
                        || rank.equals("Queen")
                        || rank.equals("King")) {
                    value = 10;
                } else {
                    value = Integer.parseInt(rank);
                }

                cards[index] = new Card(rank, suit, value);
                index++;
            }
        }

        nextCard = 0;
    }

    // Shuffles the deck with O(n) time complexity
    public void shuffle() {

        for (int i = cards.length - 1; i > 0; i--) {

            int j = random.nextInt(i + 1);

            Card temp = cards[i];
            cards[i] = cards[j];
            cards[j] = temp;
        }

        nextCard = 0;
    }

    // prevents same card being drawn twice
    public Card drawCard() {

        if (nextCard >= cards.length) {
            return null;
        }

        Card drawnCard = cards[nextCard];
        nextCard++;

        return drawnCard;
    }

    public int getRemainingCards() {
        return cards.length - nextCard;
    }
}
