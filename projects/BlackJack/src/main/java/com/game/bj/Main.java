package com.game.bj;

import com.game.bj.billing.BillingService;
import com.game.bj.billing.BillingServiceImpl;
import com.game.bj.config.GameRules;
import com.game.bj.dealer.RandomDealerStrategy;
import com.game.bj.deck.ShuffledDeckFactory;
import com.game.bj.game.GameRound;
import com.game.bj.game.GameSession;
import com.game.bj.game.PlayerTurn;
import com.game.bj.rules.BlackJackScoreCalculator;
import com.game.bj.rules.DefaultResultEvaluator;
import com.game.bj.rules.ScoreCalculator;
import com.game.bj.ui.ConsoleInput;
import com.game.bj.ui.ConsoleOutput;
import com.game.bj.ui.GameInput;
import com.game.bj.ui.GameOutput;
import java.util.Random;
import java.util.Scanner;

/**
 * Composition root: wires all dependencies together and starts the game.
 */
public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        GameOutput output = new ConsoleOutput(System.out);
        ScoreCalculator scoreCalculator = new BlackJackScoreCalculator();
        BillingService billingService = new BillingServiceImpl();

        GameInput input = new ConsoleInput(
                new Scanner(System.in),
                System.out,
                billingService,
                output);
        
        GameRound gameRound = new GameRound(
                new PlayerTurn(scoreCalculator, input, output),
                new RandomDealerStrategy(random),
                scoreCalculator,
                new DefaultResultEvaluator(),
                output,
                billingService);

        GameSession session = new GameSession(
                gameRound,
                ShuffledDeckFactory.of(GameRules.DEFAULT_DECKS, random),
                input,
                output,
                billingService);

        session.start(args.length == 0 ? "UAH": args[0]);
    }
}
