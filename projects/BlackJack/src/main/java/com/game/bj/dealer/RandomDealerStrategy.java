package com.game.bj.dealer;

import static com.game.bj.config.GameRules.DEALER_MAX_CARDS;
import static com.game.bj.config.GameRules.DEALER_MIN_CARDS;

import com.game.bj.deck.Deck;
import com.game.bj.model.Hand;
import java.util.Random;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Dealer takes a random number of cards (from 2 to 5) regardless of the score.
 */
@RequiredArgsConstructor
public class RandomDealerStrategy implements DealerStrategy {

    @NonNull
    private final Random random;

    @Override
    public void play(Hand hand, Deck deck) {
        int numberOfCards = random.nextInt(DEALER_MIN_CARDS, DEALER_MAX_CARDS + 1);
        for (int i = 0; i < numberOfCards; i++) {
            hand.add(deck.dealCard());
        }
    }
}
