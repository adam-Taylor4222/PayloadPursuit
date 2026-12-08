// COM498 Algorithms and Data Structures CW2
// Payload Pursuit Version D
// Student Name: Adam Taylor
// Student ID: B01022658

public class Main {

    public static void main(String[] args) {


        System.out.println("Payload Pursuit");


        Game game = new Game();

        System.out.println("Undershoot test: "
                + Scoring.calculateScore(35, 40));

        System.out.println("Overshoot test: "
                + Scoring.calculateScore(43, 40));

        System.out.println("Perfect hit test: "
                + Scoring.calculateScore(40, 40));

        game.playSingleRound();
    }
}