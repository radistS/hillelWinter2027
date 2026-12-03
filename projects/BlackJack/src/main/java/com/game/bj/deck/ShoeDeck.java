package com.game.bj.deck;

import com.game.bj.exception.DeckException;
import com.game.bj.model.Card;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Deck of cards in a fixed order. The first card of the collection is the top of the deck.
 */
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class ShoeDeck implements Deck {

    static final String EMPTY_DECK_MESSAGE = "Deck is empty";
    static final String NULL_CARD_MESSAGE = "Deck must not contain null cards";

    private final Deque<Card> cards;

    public static ShoeDeck of(@NonNull Collection<Card> cards) {
        if (cards.stream().anyMatch(Objects::isNull)) {
            throw new DeckException(NULL_CARD_MESSAGE);
        }
        return new ShoeDeck(new ArrayDeque<>(cards));
    }

    @Override
    public Card dealCard() {
        if (cards.isEmpty()) {
            throw new DeckException(EMPTY_DECK_MESSAGE);
        }
        return cards.pollFirst();
    }

    @Override
    public int size() {
        return cards.size();
    }

    @Override
    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
