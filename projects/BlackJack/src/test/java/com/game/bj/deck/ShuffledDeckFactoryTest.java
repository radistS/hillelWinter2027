package com.game.bj.deck;

import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.exception.DeckException;
import com.game.bj.model.Card;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

class ShuffledDeckFactoryTest {

    @ParameterizedTest
    @CsvSource({"1, 52", "2, 104", "8, 416"})
    void create_containsAllCardsOfAllDecks(int decks, int expectedSize) {
        Deck deck = ShuffledDeckFactory.of(decks, new Random()).create();
        assertEquals(expectedSize, deck.size());
    }

    @Test
    void create_singleDeck_hasNoDuplicates() {
        Deck deck = ShuffledDeckFactory.of(1, new Random()).create();
        Set<Card> cards = new HashSet<>();
        while (!deck.isEmpty()) {
            cards.add(deck.dealCard());
        }
        assertEquals(52, cards.size());
    }

    @Test
    void create_returnsNewDeckEveryTime() {
        DeckFactory factory = ShuffledDeckFactory.of(1, new Random());
        Deck first = factory.create();
        first.dealCard();
        assertEquals(52, factory.create().size());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 9})
    void invalidNumberOfDecks_throws(int decks) {
        DeckException e = assertThrows(DeckException.class, () -> ShuffledDeckFactory.of(decks, new Random()));
        assertEquals(ShuffledDeckFactory.DECK_COUNT_MESSAGE, e.getMessage());
    }

    @Test
    void nullRandom_throwsNpe() {
        assertThrows(NullPointerException.class, () -> ShuffledDeckFactory.of(1, null));
    }
}
