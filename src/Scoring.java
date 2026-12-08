public class Scoring {

    // Calculates player score using Ruleset in RuleConfig
    public static int calculateScore(int total, int target) {

        if (total < target) {
            return target - total;

        } else if (total > target) {
            return (total - target)
                    * RuleConfig.OVERSHOOT_MULTIPLIER;

        } else {
            return RuleConfig.PERFECT_HIT_BONUS;
        }
    }
}
