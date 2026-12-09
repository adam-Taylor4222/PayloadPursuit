public class Scoring {

    // Calculates the round score.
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

    // The ace optimisation is not used in a way to get closest to the target score but instead -
    //to reduce the round score as thr lower player score wins I think this is closer to human behaviour
    public static int optimiseAces(int total, int aceCount, int target) {

        int bestTotal = total;
        int bestScore = calculateScore(total, target);

        for (int i = 1; i <= aceCount; i++) {

            int alternativeTotal = total - (i * 10);

            int alternativeScore =
                    calculateScore(alternativeTotal, target);

            if (alternativeScore < bestScore) {

                bestScore = alternativeScore;
                bestTotal = alternativeTotal;
            }
        }

        return bestTotal;
    }

    // Adjusts the target according to both players' round totals.
    public static int adjustTarget(int target, int total1, int total2) {

        if (total1 < target && total2 < target) {

            return target + RuleConfig.UNDERSHOOT_SHIFT;

        } else if (total1 > target && total2 > target) {

            return target + RuleConfig.OVERSHOOT_SHIFT;

        } else {

            return target;
        }
    }
}
