package com.game.bj;

import com.game.bj.model.Card;
import com.game.bj.model.Hand;
import com.game.bj.model.Rank;
import com.game.bj.model.Suit;

public final class TestCards {

    private TestCards() {
    }

    public static Card card(Rank rank) {
        return new Card(Suit.Hearts, rank);
    }

    public static Hand hand(Rank... ranks) {
        Hand hand = new Hand();
        for (Rank rank : ranks) {
            hand.add(card(rank));
        }
        return hand;
    }
}
