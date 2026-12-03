package com.game.bj.model;

import lombok.NonNull;
import lombok.Value;

/**
 * Immutable card: Lombok generates constructor, getters, equals and hashCode.
 */
@Value
public class Card {

    @NonNull Suit suit;
    @NonNull Rank rank;

    public int getCost() {
        return rank.getCost();
    }

    @Override
    public String toString() {
        return rank.getName() + suit.getSymbol();
    }
}
