package com.game.bj.deck;

import static com.game.bj.TestCards.card;
import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.exception.DeckException;
import com.game.bj.model.Card;
import com.game.bj.model.Rank;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class ShoeDeckTest {

    @Test
    void dealCard_returnsCardsFromTopInOrder() {
        Card first = card(Rank.Two);
        Card second = card(Rank.Three);
        Deck deck = ShoeDeck.of(List.of(first, second));

        assertEquals(2, deck.size());
        assertSame(first, deck.dealCard());
        assertSame(second, deck.dealCard());
        assertTrue(deck.isEmpty());
    }

    @Test
    void deckIsIndependentFromSourceCollection() {
        List<Card> source = new ArrayList<>(List.of(card(Rank.Two)));
        Deck deck = ShoeDeck.of(source);
        source.clear();
        assertEquals(1, deck.size());
    }

    @Test
    void nullCardInside_throwsDeckException() {
        DeckException e = assertThrows(DeckException.class,
                () -> ShoeDeck.of(Arrays.asList(card(Rank.Two), null)));
        assertEquals(ShoeDeck.NULL_CARD_MESSAGE, e.getMessage());
    }

    @Test
    void nullCards_throwsNpe() {
        assertThrows(NullPointerException.class, () -> ShoeDeck.of(null));
    }

    @Test
    void dealCard_emptyDeck_throwsDeckException() {
        Deck deck = ShoeDeck.of(List.of());
        DeckException e = assertThrows(DeckException.class, deck::dealCard);
        assertEquals(ShoeDeck.EMPTY_DECK_MESSAGE, e.getMessage());
    }
}
