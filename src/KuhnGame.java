import java.util.Random;

/** Plays one hand of Kuhn poker (cards J < Q < K, each player antes 1). */
public class KuhnGame {
    private final Random randomNumberGenerator; // used for dealing cards and for mixed-strategy coin flips
    private final boolean printEachHand;        // true = print every hand as it is played

    public KuhnGame(Random randomNumberGenerator, boolean printEachHand) {
        this.randomNumberGenerator = randomNumberGenerator;
        this.printEachHand = printEachHand;
    }

    // Turns a card into a number so we can compare them: J = 1, Q = 2, K = 3
    private int rank(char card) {
        if (card == 'J') {
            return 1;
        } else if (card == 'Q') {
            return 2;
        } else {
            return 3; // must be a K
        }
    }

    // Asks a strategy for its probability, then "flips a weighted coin".
    // Returns true if the player takes the aggressive action (bet or call).
    private boolean takesAggressiveAction(Strategy strategy, char card, String history) {
        double probability = strategy.aggressiveProb(card, history);
        double randomNumber = randomNumberGenerator.nextDouble(); // between 0.0 and 1.0
        return randomNumber < probability;
    }

    // Returns Player 1's net winnings for the hand (Player 2's is the negative).
    public int playHand(Strategy player1, Strategy player2) {
        // Deal two different cards
        char[] deck = {'J', 'Q', 'K'};
        int index1 = randomNumberGenerator.nextInt(3);
        int index2 = randomNumberGenerator.nextInt(3);
        while (index2 == index1) {
            index2 = randomNumberGenerator.nextInt(3); // redraw until it's a different card
        }
        char card1 = deck[index1];
        char card2 = deck[index2];

        // +1 if Player 1 would win a showdown, -1 if Player 2 would
        int showdownResult;
        if (rank(card1) > rank(card2)) {
            showdownResult = 1;
        } else {
            showdownResult = -1;
        }

        String handLog = "P1: " + card1 + ", P2: " + card2;
        int result;

        if (takesAggressiveAction(player1, card1, "")) {                 // P1 bets
            handLog += " | P1 bets";
            if (takesAggressiveAction(player2, card2, "b")) {            // P2 calls
                handLog += " | P2 calls";
                result = 2 * showdownResult;
            } else {                                                     // P2 folds
                handLog += " | P2 folds";
                result = 1;
            }
        } else {                                                         // P1 checks
            handLog += " | P1 checks";
            if (takesAggressiveAction(player2, card2, "c")) {            // P2 bets
                handLog += " | P2 bets";
                if (takesAggressiveAction(player1, card1, "cb")) {       // P1 calls
                    handLog += " | P1 calls";
                    result = 2 * showdownResult;
                } else {                                                 // P1 folds
                    handLog += " | P1 folds";
                    result = -1;
                }
            } else {                                                     // P2 checks
                handLog += " | P2 checks";
                result = showdownResult;
            }
        }

        if (printEachHand) {
            System.out.println(handLog + " | P1 net: " + result);
        }
        return result;
    }
}