package com.game.bj.game;

import static com.game.bj.config.GameRules.DEALER_NAME;

import com.game.bj.billing.BillingService;
import com.game.bj.deck.DeckFactory;
import com.game.bj.model.GameResult;
import com.game.bj.model.GameStatistics;
import com.game.bj.model.Player;
import com.game.bj.ui.GameInput;
import com.game.bj.ui.GameOutput;
import java.math.BigInteger;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Series of games: asks player data, plays rounds with a fresh deck each time, prints the summary.
 */
@RequiredArgsConstructor
public class GameSession {

    static final String NEXT_GAME_QUESTION = "Next game...";

    @NonNull
    private final GameRound gameRound;
    @NonNull
    private final DeckFactory deckFactory;
    @NonNull
    private final GameInput input;
    @NonNull
    private final GameOutput output;
    @NonNull
    private final BillingService billingService;

    public GameStatistics start(String local) {
        output.showTitle();
        Player player = new Player(
                input.askName(),
                input.createAmount(local));
        int numberOfGames = input.askNumberOfGames();
        output.showWelcome(player.getName());

        Player dealer = new Player(DEALER_NAME, null);
        GameStatistics statistics = GameStatistics.of(numberOfGames);

        for (int round = 1; round <= numberOfGames; round++) {
            output.showRoundHeader(round, numberOfGames);
            int bet = input.putBet(player.getAmount());
            GameResult result = gameRound.play(player, dealer, deckFactory.create());
            statistics.record(result);
            billingService.updateAmount(result, player.getAmount(), BigInteger.valueOf(bet));
            output.showBalance(player.getAmount());
            boolean lastRound = round == numberOfGames;
            if (!lastRound && !input.askYesNo(NEXT_GAME_QUESTION)) {
                break;
            }
        }

        output.showSummary(statistics);
        output.showGoodbye();
        return statistics;
    }
}
