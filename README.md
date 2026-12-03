# Kuhn Poker: Solving a Zero-Sum Game with the Minimax Theorem and the Simplex Method

A Java simulation of Kuhn poker, played with the optimal mixed strategies found by solving the game mathematically.

## The game
Kuhn poker uses a 3-card deck (J < Q < K). Each player antes 1 chip and receives one card. Player 1 may check or bet 1. If P1 checks, P2 may check or bet; if someone bets, the other player may call or fold. The higher card wins at showdown.

## Method
1. **Payoff matrix.** Each player's pure strategy is a full plan covering every decision (6 binary choices), giving a 64 x 64 matrix. Each entry is Player 1's winnings summed over the 6 equally likely deals.
2. **Dominance reduction.** Removing dominated plays (never call with a J, always call with a K, never bet a Q as an opener, and so on) reduces the game to an 8 x 4 matrix.
3. **Von Neumann's minimax theorem.** The reduced game has no saddle point (maximin does not equal minimax over pure strategies). The minimax theorem guarantees that the game still has a value and that each player has an optimal mixed strategy, with max-min equal to min-max over mixed strategies.
4. **Linear programming and the simplex method.** Every entry was shifted by +4 so the game value is positive, then the game was written as a linear program and solved with the simplex method (Tucker tableau pivoting).
5. **Un-shifting.** The shifted value 11/3 minus 4 gives -1/3. Since entries are sums over 6 deals, the value is -1/18 chip per hand.

## Results
- **Game value:** -1/18 per hand for Player 1 (Player 2 has a small built-in advantage).
- **Player 1 optimal strategy, p':** FCC with probability 1/3 and FFC with probability 2/3. In words: always check first, always fold a J and call with a K when bet into, and call with a Q 1/3 of the time. This is one of a family of optimal strategies for Player 1, so the solution is not unique.
- **Player 2 optimal strategy, q':** BC with probability 1/3 and XF with probability 2/3. In words: after a check, bluff-bet a J 1/3 of the time and always bet a K; facing a bet, always call with a K, never call with a J, and call with a Q 1/3 of the time. This solution is unique.
- **Simulation:** 1,000,000 hands of optimal vs. optimal gave an average of -0.0567 for Player 1, close to the theoretical -0.0556.

## Project structure
- `src/Strategy.java`: interface for a strategy (probability of betting or calling for a given card and history)
- `src/KuhnGame.java`: plays one hand of Kuhn poker
- `src/MyStrategy.java`: the optimal strategies from the simplex solution
- `src/Main.java`: prints sample hands and runs the simulation
- `docs/`: presentation slides

## How to run
Open the project in IntelliJ IDEA (or any Java IDE with JDK 17+) and run `Main.java`.