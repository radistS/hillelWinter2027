package com.game.bj.model;

import static com.game.bj.TestCards.card;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HandTest {

    @Test
    void newHand_isEmpty() {
        Hand hand = new Hand();
        assertTrue(hand.isEmpty());
        assertEquals(0, hand.size());
    }

    @Test
    void add_andClear() {
        Hand hand = new Hand();
        hand.add(card(Rank.Two));
        hand.add(card(Rank.Ace));
        assertEquals(2, hand.size());
        assertFalse(hand.isEmpty());
        assertEquals("[2♥, A♥]", hand.toString());

        hand.clear();
        assertTrue(hand.isEmpty());
    }

    @Test
    void getCards_isUnmodifiable() {
        Hand hand = new Hand();
        hand.add(card(Rank.Two));
        assertThrows(UnsupportedOperationException.class, () -> hand.getCards().add(card(Rank.Three)));
    }

    @Test
    void add_null_throwsNpe() {
        assertThrows(NullPointerException.class, () -> new Hand().add(null));
    }
}
