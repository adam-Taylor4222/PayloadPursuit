public class RuleConfig {

    // Centralised ruleset config for payload pursuit.
    // Allows game rules to be changed without modifying other classes.

    public static final int ROUNDS = 5;
    public static final int INITIAL_TARGET = 40;

    // Scoring
    public static final int OVERSHOOT_MULTIPLIER = 3;
    public static final int PERFECT_HIT_BONUS = -5;

    // Target adjustment
    public static final int UNDERSHOOT_SHIFT = 5;
    public static final int OVERSHOOT_SHIFT = -5;

    // Simulation
    public static final int BOT_MIN_GUESS = 3;
    public static final int BOT_MAX_GUESS = 7;
    public static final int BOT_SECOND_PLAYER_OFFSET = 1;

    // Ensures both players can draw from the same 52-card deck.
    public static final int MAX_CARD_GUESS = 26;

    // Number of available simulated players.
    public static final int BOT_COUNT = 10;

    // Average card value before Ace optimisation.
    // Used by the intelligent bot to estimate an appropriate guess.
    public static final double AVERAGE_CARD_VALUE = 95.0 / 13.0;
}