package com.game.bj.service;

import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.dto.Card;
import com.game.bj.dto.GameResult;
import com.game.bj.dto.Rank;
import com.game.bj.dto.Suit;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

class GameServiceTest {

    private GameService service;

    @BeforeEach
    void setUp() {
        service = new GameService();
    }

    private static Card card(Rank rank) {
        return new Card(Suit.Hearts, rank);
    }

    private static Stack<Card> fullDeck() {
        DeckService ds = new DeckService();
        ds.createDeck(1);
        return ds.getDeck();
    }

    // ---------- calculateHandScore ----------

    @Test
    void calculateHandScore_emptyHand_returnsZero() {
        assertEquals(0, service.calculateHandScore(new ArrayList<>()));
    }

    @ParameterizedTest
    @EnumSource(Rank.class)
    void calculateHandScore_singleCard_returnsCardCost(Rank rank) {
        assertEquals(rank.getCost(), service.calculateHandScore(List.of(card(rank))));
    }

    @Test
    void calculateHandScore_twoCards_sumsCosts() {
        assertEquals(15, service.calculateHandScore(List.of(card(Rank.Five), card(Rank.Ten))));
    }

    @Test
    void calculateHandScore_faceCards_countAsTen() {
        assertEquals(20, service.calculateHandScore(List.of(card(Rank.Jack), card(Rank.Queen))));
        assertEquals(20, service.calculateHandScore(List.of(card(Rank.King), card(Rank.Ten))));
    }

    @Test
    void calculateHandScore_blackJack_aceAndTen_returns21() {
        assertEquals(21, service.calculateHandScore(List.of(card(Rank.Ace), card(Rank.King))));
    }

    @Test
    void calculateHandScore_twoAces_returns21() {
        assertEquals(21, service.calculateHandScore(List.of(card(Rank.Ace), card(Rank.Ace))));
    }

    @Test
    void calculateHandScore_threeCardsSumming22_isNotReducedTo21() {
        // 22 → 21 rule applies only to a two-card hand
        assertEquals(22, service.calculateHandScore(
                List.of(card(Rank.Ace), card(Rank.Nine), card(Rank.Two))));
    }

    @Test
    void calculateHandScore_threeCards_sumsCosts() {
        assertEquals(21, service.calculateHandScore(
                List.of(card(Rank.Seven), card(Rank.Seven), card(Rank.Seven))));
    }

    @Test
    void calculateHandScore_bust_returnsRealSum() {
        assertEquals(30, service.calculateHandScore(
                List.of(card(Rank.King), card(Rank.Queen), card(Rank.Jack))));
    }

    @Test
    void calculateHandScore_aceAlwaysCountsEleven() {
        // current implementation has no soft-ace logic: A + 9 + 5 = 25
        assertEquals(25, service.calculateHandScore(
                List.of(card(Rank.Ace), card(Rank.Nine), card(Rank.Five))));
    }

    @Test
    void calculateHandScore_doesNotModifyHand() {
        List<Card> hand = new ArrayList<>(List.of(card(Rank.Two), card(Rank.Three)));
        service.calculateHandScore(hand);
        assertEquals(2, hand.size());
    }

    @Test
    void calculateHandScore_nullHand_throwsNpe() {
        assertThrows(NullPointerException.class, () -> service.calculateHandScore(null));
    }

    // ---------- getComputerHand ----------

    @RepeatedTest(50)
    void getComputerHand_returnsBetweenTwoAndFiveCards() {
        List<Card> hand = service.getComputerHand(fullDeck());
        assertTrue(hand.size() >= 2 && hand.size() <= 5, "size was " + hand.size());
    }

    @RepeatedTest(20)
    void getComputerHand_removesDealtCardsFromDeck() {
        Stack<Card> deck = fullDeck();
        List<Card> hand = service.getComputerHand(deck);
        assertEquals(52 - hand.size(), deck.size());
    }

    @Test
    void getComputerHand_takesCardsFromTopOfDeck() {
        Stack<Card> deck = new Stack<>();
        Card bottom = card(Rank.Two);
        Card c1 = card(Rank.Three);
        Card c2 = card(Rank.Four);
        Card c3 = card(Rank.Five);
        Card c4 = card(Rank.Six);
        Card top = card(Rank.Seven);
        deck.addAll(List.of(bottom, c1, c2, c3, c4, top));

        List<Card> hand = service.getComputerHand(deck);

        assertSame(top, hand.get(0));
        assertSame(c4, hand.get(1));
        assertSame(bottom, deck.firstElement()); // at most 5 cards taken, bottom stays
    }

    @Test
    void getComputerHand_noDuplicateCardsInHand() {
        List<Card> hand = service.getComputerHand(fullDeck());
        assertEquals(hand.size(), hand.stream().distinct().count());
    }

    @Test
    void getComputerHand_emptyDeck_throws() {
        assertThrows(EmptyStackException.class, () -> service.getComputerHand(new Stack<>()));
    }

    @Test
    void getComputerHand_oneCardDeck_throws() {
        Stack<Card> deck = new Stack<>();
        deck.push(card(Rank.Ace));
        assertThrows(EmptyStackException.class, () -> service.getComputerHand(deck));
    }

    @Test
    void getComputerHand_nullDeck_throwsNpe() {
        assertThrows(NullPointerException.class, () -> service.getComputerHand(null));
    }

    // ---------- getGameResult ----------

    @ParameterizedTest(name = "player={0}, computer={1} -> {2}")
    @CsvSource({
            // both bust
            "22, 22, LOSE",
            "25, 30, LOSE",
            "30, 22, LOSE",
            // only computer busts
            "21, 22, PLAYER",
            "10, 25, PLAYER",
            "2, 30, PLAYER",
            // only player busts
            "22, 21, COMPUTER",
            "25, 10, COMPUTER",
            "30, 2, COMPUTER",
            // nobody busts, player higher
            "21, 20, PLAYER",
            "20, 19, PLAYER",
            "18, 2, PLAYER",
            // nobody busts, computer higher
            "20, 21, COMPUTER",
            "19, 20, COMPUTER",
            "2, 18, COMPUTER",
            // draw
            "21, 21, DRAW",
            "17, 17, DRAW",
            "0, 0, DRAW"
    })
    void getGameResult(int pScore, int cScore, GameResult expected) {
        assertEquals(expected, service.getGameResult(pScore, cScore));
    }

    @Test
    void getGameResult_boundary21IsNotBust() {
        assertEquals(GameResult.DRAW, service.getGameResult(21, 21));
        assertEquals(GameResult.LOSE, service.getGameResult(22, 22));
    }
}
