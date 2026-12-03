package com.game.bj.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class GameRules {

    public static final int BLACKJACK = 21;
    public static final int TWO_ACES_SCORE = 22;
    public static final int INITIAL_HAND_SIZE = 2;

    public static final int MIN_DECKS = 1;
    public static final int MAX_DECKS = 8;
    public static final int DEFAULT_DECKS = 1;

    public static final int DEALER_MIN_CARDS = 2;
    public static final int DEALER_MAX_CARDS = 5;

    public static final String DEALER_NAME = "Computer";
}
