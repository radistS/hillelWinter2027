package com.game.bj.game;

import static com.game.bj.TestCards.card;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.game.bj.dealer.DealerStrategy;
import com.game.bj.deck.Deck;
import com.game.bj.model.GameResult;
import com.game.bj.model.Hand;
import com.game.bj.model.Player;
import com.game.bj.model.Rank;
import com.game.bj.rules.BlackJackScoreCalculator;
import com.game.bj.rules.DefaultResultEvaluator;
import com.game.bj.ui.GameOutput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

class GameRoundTest {

    private PlayerTurn playerTurn;
    private DealerStrategy dealerStrategy;
    private GameOutput output;
    private GameRound round;
    private Deck deck;

    @BeforeEach
    void setUp() {
        playerTurn = mock(PlayerTurn.class);
        dealerStrategy = mock(DealerStrategy.class);
        output = mock(GameOutput.class);
        deck = mock(Deck.class);
        round = new GameRound(playerTurn, dealerStrategy,
                new BlackJackScoreCalculator(), new DefaultResultEvaluator(), output);
    }

    @Test
    void play_clearsHands_playsTurns_andEvaluatesResult() {
        Player player = new Player("Bob");
        Player dealer = new Player("Computer");
        player.getHand().add(card(Rank.Two));   // leftovers from previous round
        dealer.getHand().add(card(Rank.Three));

        doAnswer(inv -> {
            Player p = inv.getArgument(0);
            p.getHand().add(card(Rank.King));
            p.getHand().add(card(Rank.Nine));
            return null;
        }).when(playerTurn).play(same(player), same(deck));
        doAnswer(inv -> {
            Hand h = inv.getArgument(0);
            h.add(card(Rank.Ten));
            h.add(card(Rank.Eight));
            return null;
        }).when(dealerStrategy).play(same(dealer.getHand()), same(deck));

        GameResult result = round.play(player, dealer, deck);

        assertEquals(GameResult.PLAYER, result);
        assertEquals(2, player.getHand().size());
        assertEquals(2, dealer.getHand().size());

        InOrder order = inOrder(playerTurn, dealerStrategy, output);
        order.verify(playerTurn).play(player, deck);
        order.verify(dealerStrategy).play(dealer.getHand(), deck);
        order.verify(output).showHand("Bob", player.getHand(), 19);
        order.verify(output).showHand("Computer", dealer.getHand(), 18);
        order.verify(output).showResult(GameResult.PLAYER);
    }

    @Test
    void nullDependencies_throwNpe() {
        var calc = new BlackJackScoreCalculator();
        var eval = new DefaultResultEvaluator();
        assertThrows(NullPointerException.class, () -> new GameRound(null, dealerStrategy, calc, eval, output));
        assertThrows(NullPointerException.class, () -> new GameRound(playerTurn, null, calc, eval, output));
        assertThrows(NullPointerException.class, () -> new GameRound(playerTurn, dealerStrategy, null, eval, output));
        assertThrows(NullPointerException.class, () -> new GameRound(playerTurn, dealerStrategy, calc, null, output));
        assertThrows(NullPointerException.class, () -> new GameRound(playerTurn, dealerStrategy, calc, eval, null));
    }
}
