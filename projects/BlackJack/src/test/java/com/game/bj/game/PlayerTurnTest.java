package com.game.bj.game;

import static com.game.bj.TestCards.card;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.game.bj.deck.Deck;
import com.game.bj.deck.ShoeDeck;
import com.game.bj.model.Player;
import com.game.bj.model.Rank;
import com.game.bj.rules.BlackJackScoreCalculator;
import com.game.bj.ui.GameInput;
import com.game.bj.ui.GameOutput;
import com.game.bj.TestCards;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTurnTest {

    private GameInput input;
    private GameOutput output;
    private PlayerTurn turn;
    private Player player;

    @BeforeEach
    void setUp() {
        input = mock(GameInput.class);
        output = mock(GameOutput.class);
        turn = new PlayerTurn(new BlackJackScoreCalculator(), input, output);
        player = new Player("Bob");
    }

    private static Deck deckOf(Rank... ranks) {
        return ShoeDeck.of(Arrays.stream(ranks).map(TestCards::card).toList());
    }

    @Test
    void playerStops_afterInitialTwoCards() {
        when(input.askYesNo(PlayerTurn.NEXT_CARD_QUESTION)).thenReturn(false);

        turn.play(player, deckOf(Rank.Two, Rank.Three, Rank.Four));

        assertEquals(2, player.getHand().size());
        verify(output).showHand(eq("Bob"), same(player.getHand()), eq(5));
    }

    @Test
    void playerTakesCards_untilSaysNo() {
        when(input.askYesNo(anyString())).thenReturn(true, false);

        Deck deck = deckOf(Rank.Two, Rank.Three, Rank.Four, Rank.Five);
        turn.play(player, deck);

        assertEquals(List.of(card(Rank.Two), card(Rank.Three), card(Rank.Four)), player.getHand().getCards());
        assertEquals(1, deck.size());
        verify(input, times(2)).askYesNo(anyString());
    }

    @Test
    void blackJack_stopsWithoutAsking() {
        turn.play(player, deckOf(Rank.Ace, Rank.King, Rank.Two));

        assertEquals(2, player.getHand().size());
        verifyNoInteractions(input);
    }

    @Test
    void bust_stopsWithoutAskingAgain() {
        when(input.askYesNo(anyString())).thenReturn(true);

        turn.play(player, deckOf(Rank.King, Rank.Queen, Rank.Five, Rank.Two));

        assertEquals(3, player.getHand().size());
        verify(input, times(1)).askYesNo(anyString());
        verify(output).showHand("Bob", player.getHand(), 25);
    }
}
