package com.game.bj.deck;

import static com.game.bj.config.GameRules.MAX_DECKS;
import static com.game.bj.config.GameRules.MIN_DECKS;

import com.game.bj.exception.DeckException;
import com.game.bj.model.Card;
import com.game.bj.model.Rank;
import com.game.bj.model.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class ShuffledDeckFactory implements DeckFactory {

    static final String DECK_COUNT_MESSAGE =
            "Number of decks must be between " + MIN_DECKS + " and " + MAX_DECKS;

    private final int numberOfDecks;
    private final Random random;

    public static ShuffledDeckFactory of(int numberOfDecks, @NonNull Random random) {
        if (numberOfDecks < MIN_DECKS || numberOfDecks > MAX_DECKS) {
            throw new DeckException(DECK_COUNT_MESSAGE);
        }
        return new ShuffledDeckFactory(numberOfDecks, random);
    }

    @Override
    public Deck create() {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < numberOfDecks; i++) {
            for (Rank rank : Rank.values()) {
                for (Suit suit : Suit.values()) {
                    cards.add(new Card(suit, rank));
                }
            }
        }
        Collections.shuffle(cards, random);
        return ShoeDeck.of(cards);
    }
}
