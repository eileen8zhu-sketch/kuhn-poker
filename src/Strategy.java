/**
 * A strategy answers one question: given my card and the betting history so far,
 * what is the probability I take the AGGRESSIVE action (bet or call)?
 *
 * History codes:
 *   ""   -> Player 1's first move      (aggressive = bet)
 *   "c"  -> Player 2 after P1 checks   (aggressive = bet)
 *   "b"  -> Player 2 after P1 bets     (aggressive = call)
 *   "cb" -> Player 1 after check-bet   (aggressive = call)
 */
public interface Strategy {
    double aggressiveProb(char card, String history);
}
