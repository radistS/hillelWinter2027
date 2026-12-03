package com.game.bj.dealer;

import static com.game.bj.TestCards.card;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.game.bj.deck.Deck;
import com.game.bj.deck.ShoeDeck;
import com.game.bj.deck.ShuffledDeckFactory;
import com.game.bj.exception.DeckException;
import com.game.bj.model.Card;
import com.game.bj.model.Hand;
import com.game.bj.model.Rank;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

class RandomDealerStrategyTest {

    private static Deck fullDeck() {
        return ShuffledDeckFactory.of(1, new Random()).create();
    }

    @RepeatedTest(50)
    void play_takesBetweenTwoAndFiveCards() {
        Hand hand = new Hand();
        Deck deck = fullDeck();
        new RandomDealerStrategy(new Random()).play(hand, deck);

        assertTrue(hand.size() >= 2 && hand.size() <= 5, "size was " + hand.size());
        assertEquals(52 - hand.size(), deck.size());
    }

    @Test
    void play_takesExactlyAsManyCardsAsRandomSays() {
        Random random = mock(Random.class);
        when(random.nextInt(2, 6)).thenReturn(3);
        Card c1 = card(Rank.Two);
        Card c2 = card(Rank.Three);
        Card c3 = card(Rank.Four);
        Deck deck = ShoeDeck.of(List.of(c1, c2, c3, card(Rank.Five)));
        Hand hand = new Hand();

        new RandomDealerStrategy(random).play(hand, deck);

        assertEquals(List.of(c1, c2, c3), hand.getCards());
        assertEquals(1, deck.size());
    }

    @Test
    void play_notEnoughCards_throws() {
        Deck deck = ShoeDeck.of(List.of(card(Rank.Ace)));
        assertThrows(DeckException.class, () -> new RandomDealerStrategy(new Random()).play(new Hand(), deck));
    }

    @Test
    void nullRandom_throwsNpe() {
        assertThrows(NullPointerException.class, () -> new RandomDealerStrategy(null));
    }
}
