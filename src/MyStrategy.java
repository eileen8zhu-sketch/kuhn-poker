/**
 * [card][situation]
 * Cards: 0 = J, 1 = Q, 2 = K.
 * Situations: 0 = "" (P1 opens), 1 = "c" (P2 after check), 2 = "b" (P2 after bet),
 *             3 = "cb" (P1 after check-bet).
 * Player 1 only uses situations 0 and 3; Player 2 only uses situations 1 and 2.
 */
public class MyStrategy implements Strategy {
    private final double[][] table = new double[3][4];

    public MyStrategy() {
        computeStrategy();
    }

    private void computeStrategy() {
        // Rows: 0 = J, 1 = Q, 2 = K
        // Columns: 0 = "" (P1 opens), 1 = "c" (P2 after check), 2 = "b" (P2 after bet), 3 = "cb" (P1 after check-bet)

        // Player 1
        table[0][0] = 0.0;       table[0][3] = 0.0;
        table[1][0] = 0.0;       table[1][3] = 1.0 / 3.0;
        table[2][0] = 0.0;       table[2][3] = 1.0;

        // Player 2
        table[0][1] = 1.0 / 3.0; table[0][2] = 0.0;
        table[1][1] = 0.0;       table[1][2] = 1.0 / 3.0;
        table[2][1] = 1.0;       table[2][2] = 1.0;
    }

    @Override
    public double aggressiveProb(char card, String history) {
        int c = card == 'J' ? 0 : (card == 'Q' ? 1 : 2);
        int s;
        switch (history) {
            case "":   s = 0; break;
            case "c":  s = 1; break;
            case "b":  s = 2; break;
            default:   s = 3; break; // "cb"
        }
        return table[c][s];
    }
}
