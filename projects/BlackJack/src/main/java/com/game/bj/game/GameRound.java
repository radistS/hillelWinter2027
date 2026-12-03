package com.game.bj.game;

import com.game.bj.billing.BillingService;
import com.game.bj.dealer.DealerStrategy;
import com.game.bj.deck.Deck;
import com.game.bj.model.GameResult;
import com.game.bj.model.Player;
import com.game.bj.rules.ResultEvaluator;
import com.game.bj.rules.ScoreCalculator;
import com.game.bj.ui.GameOutput;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GameRound {

    @NonNull
    private final PlayerTurn playerTurn;
    @NonNull
    private final DealerStrategy dealerStrategy;
    @NonNull
    private final ScoreCalculator scoreCalculator;
    @NonNull
    private final ResultEvaluator resultEvaluator;
    @NonNull
    private final GameOutput output;
    @NonNull
    private final BillingService  billingService;

    public GameResult play(Player player, Player dealer, Deck deck) {
        player.getHand().clear();
        dealer.getHand().clear();

        playerTurn.play(player, deck);
        dealerStrategy.play(dealer.getHand(), deck);

        int playerScore = scoreCalculator.calculate(player.getHand());
        int dealerScore = scoreCalculator.calculate(dealer.getHand());

        output.showHand(player.getName(), player.getHand(), playerScore);
        output.showHand(dealer.getName(), dealer.getHand(), dealerScore);

        GameResult result = resultEvaluator.evaluate(playerScore, dealerScore);
        output.showResult(result);
        return result;
    }
}
