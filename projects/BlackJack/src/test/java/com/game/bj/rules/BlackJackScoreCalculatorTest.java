package com.game.bj.rules;

import static com.game.bj.TestCards.hand;
import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.model.Hand;
import com.game.bj.model.Rank;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class BlackJackScoreCalculatorTest {

    private final ScoreCalculator calculator = new BlackJackScoreCalculator();

    @Test
    void emptyHand_returnsZero() {
        assertEquals(0, calculator.calculate(new Hand()));
    }

    @ParameterizedTest
    @EnumSource(Rank.class)
    void singleCard_returnsCardCost(Rank rank) {
        assertEquals(rank.getCost(), calculator.calculate(hand(rank)));
    }

    @Test
    void twoCards_sumsCosts() {
        assertEquals(15, calculator.calculate(hand(Rank.Five, Rank.Ten)));
    }

    @Test
    void faceCards_countAsTen() {
        assertEquals(20, calculator.calculate(hand(Rank.Jack, Rank.Queen)));
        assertEquals(20, calculator.calculate(hand(Rank.King, Rank.Ten)));
    }

    @Test
    void blackJack_aceAndTen_returns21() {
        assertEquals(21, calculator.calculate(hand(Rank.Ace, Rank.King)));
    }

    @Test
    void twoAces_returns21() {
        assertEquals(21, calculator.calculate(hand(Rank.Ace, Rank.Ace)));
    }

    @Test
    void threeCardsSumming22_isNotReducedTo21() {
        assertEquals(22, calculator.calculate(hand(Rank.Ace, Rank.Nine, Rank.Two)));
    }

    @Test
    void threeCards_sumsCosts() {
        assertEquals(21, calculator.calculate(hand(Rank.Seven, Rank.Seven, Rank.Seven)));
    }

    @Test
    void bust_returnsRealSum() {
        assertEquals(30, calculator.calculate(hand(Rank.King, Rank.Queen, Rank.Jack)));
    }

    @Test
    void aceAlwaysCountsEleven() {
        assertEquals(25, calculator.calculate(hand(Rank.Ace, Rank.Nine, Rank.Five)));
    }

    @Test
    void doesNotModifyHand() {
        Hand hand = hand(Rank.Two, Rank.Three);
        calculator.calculate(hand);
        assertEquals(2, hand.size());
    }

    @Test
    void nullHand_throwsNpe() {
        assertThrows(NullPointerException.class, () -> calculator.calculate(null));
    }
}
