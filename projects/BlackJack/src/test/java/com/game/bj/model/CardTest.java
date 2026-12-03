package com.game.bj.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CardTest {

    @Test
    void toString_rankAndSuitSymbol() {
        assertEquals("10♠", new Card(Suit.Spades, Rank.Ten).toString());
        assertEquals("A♥", new Card(Suit.Hearts, Rank.Ace).toString());
    }

    @Test
    void getCost_delegatesToRank() {
        assertEquals(10, new Card(Suit.Clubs, Rank.King).getCost());
    }

    @Test
    void equalCards() {
        assertEquals(new Card(Suit.Diamonds, Rank.Two), new Card(Suit.Diamonds, Rank.Two));
    }

    @Test
    void nullArguments_throwNpe() {
        assertThrows(NullPointerException.class, () -> new Card(null, Rank.Two));
        assertThrows(NullPointerException.class, () -> new Card(Suit.Clubs, null));
    }
}
