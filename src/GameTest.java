public class GameTest {

    public static void main(String[] args) {

        System.out.println("_Ace Optimisation Tests_");

        System.out.println("No Aces: "
                + Scoring.optimiseAces(43, 0, 40));

        System.out.println("One Ace reduced: "
                + Scoring.optimiseAces(43, 1, 40));

        System.out.println("Ace retained: "
                + Scoring.optimiseAces(41, 1, 40));

        System.out.println("Multiple Aces: "
                + Scoring.optimiseAces(60, 2, 40));

        System.out.println("Perfect hit retained: "
                + Scoring.optimiseAces(40, 2, 40));

        System.out.println("Equal score, Ace retained: "
                + Scoring.optimiseAces(42, 1, 40));

        System.out.println("\n--- Target Adjustment Tests ---");

        System.out.println("Both undershoot: "
                + Scoring.adjustTarget(40, 35, 38));

        System.out.println("Both overshoot: "
                + Scoring.adjustTarget(40, 43, 47));

        System.out.println("Mixed results: "
                + Scoring.adjustTarget(40, 35, 43));

        System.out.println("One perfect hit: "
                + Scoring.adjustTarget(40, 40, 35));

        System.out.println("Both perfect hits: "
                + Scoring.adjustTarget(40, 40, 40));

        System.out.println("\n--- Dynamic Array Test ---");

        PlayerList testList = new PlayerList();

        for (int i = 1; i <= 15; i++) {

            testList.add(new Player("TestPlayer" + i));
        }

        System.out.println("Expected size: 15");
        System.out.println("Actual size: " + testList.size());

        System.out.println("First player: "
                + testList.get(0).getName());

        System.out.println("Last player: "
                + testList.get(14).getName());
    }
}