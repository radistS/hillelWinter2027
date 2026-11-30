package com.game.bj.service;

import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.dto.Card;
import com.game.bj.exception.DeckException;
import java.util.Stack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DeckServiceTest {

    private DeckService service;

    @BeforeEach
    void testPrecondition() {
        service = new DeckService();
    }
    @Test
    void createDeck() {
        service.createDeck(1);
        assertEquals(52, service.getCardCount());

        service.createDeck(2);
        assertEquals(104, service.getCardCount());
    }

    @Test
    void createDeck_exception() {
         assertThrows(DeckException.class, () -> service.createDeck(0));
         assertThrows(DeckException.class, () -> service.createDeck(9));
         assertDoesNotThrow(() -> service.createDeck(5));
    }

    @Test
    void getCardCount() {
        service.createDeck(1);
        service.dealCard();
        service.dealCard();
        assertEquals(50, service.getCardCount());
    }

    @Test
    void dealCard() {
        service.createDeck(1);
        service.dealCard();
        assertEquals(51, service.getCardCount());
    }

    @Test
    void getDeck() {
        Stack<Card> deck = service.getDeck();
        assertNotNull(deck);
        assertEquals(0, service.getDeck().size());
    }
}
