package com.game.bj.dealer;

import com.game.bj.deck.Deck;
import com.game.bj.model.Hand;

public interface DealerStrategy {

    void play(Hand hand, Deck deck);
}
