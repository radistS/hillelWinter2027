package com.game.bj.rules;

import static com.game.bj.config.GameRules.BLACKJACK;
import static com.game.bj.config.GameRules.INITIAL_HAND_SIZE;
import static com.game.bj.config.GameRules.TWO_ACES_SCORE;

import com.game.bj.model.Card;
import com.game.bj.model.Hand;

/**
 * Ace always counts as 11. The only exception is two aces in the initial hand, which count as 21.
 */
public class BlackJackScoreCalculator implements ScoreCalculator {

    @Override
    public int calculate(Hand hand) {
        int score = hand.getCards().stream()
                .mapToInt(Card::getCost)
                .sum();
        return isTwoAces(hand, score) ? BLACKJACK : score;
    }

    private boolean isTwoAces(Hand hand, int score) {
        return hand.size() == INITIAL_HAND_SIZE && score == TWO_ACES_SCORE;
    }
}
