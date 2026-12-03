package com.game.bj.deck;

import com.game.bj.model.Card;

public interface Deck {

    Card dealCard();

    int size();

    boolean isEmpty();
}
