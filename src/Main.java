import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random randomNumberGenerator = new Random(42);
        Strategy myStrategy = new MyStrategy();

        // Show a few hands so you can see the game being played
        System.out.println("--- Sample hands (optimal vs. optimal) ---");
        KuhnGame printingGame = new KuhnGame(randomNumberGenerator, true);
        for (int i = 0; i < 5; i++) {
            printingGame.playHand(myStrategy, myStrategy);
        }

        // Simulate many hands and average Player 1's winnings
        int numberOfHands = 1_000_000;
        double average = simulate(myStrategy, myStrategy, numberOfHands, randomNumberGenerator);

        System.out.println();
        System.out.println("Hands simulated:             " + numberOfHands);
        System.out.printf("Average P1 payoff:           %.4f%n", average);
        System.out.printf("Theoretical value (-1/18):   %.4f%n", -1.0 / 18);
    }

    // Plays many hands and returns Player 1's average winnings per hand
    static double simulate(Strategy player1, Strategy player2, int numberOfHands, Random randomNumberGenerator) {
        KuhnGame quietGame = new KuhnGame(randomNumberGenerator, false);
        long totalWinnings = 0;
        for (int i = 0; i < numberOfHands; i++) {
            totalWinnings += quietGame.playHand(player1, player2);
        }
        return (double) totalWinnings / numberOfHands;
    }
}