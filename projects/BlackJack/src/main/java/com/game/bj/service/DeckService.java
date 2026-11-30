package com.game.bj.service;

import com.game.bj.dto.Card;
import com.game.bj.dto.Rank;
import com.game.bj.dto.Suit;
import com.game.bj.exception.DeckException;
import java.util.Collections;
import java.util.Stack;
import lombok.Getter;

public class DeckService {

    public final String DECK_EXCEPTION = "Number of deck must be between 1 to 8 ...";

    @Getter
    private Stack<Card> deck = new Stack<>();

    public void createDeck(int deckNumber){
        deck.clear();

        if (deckNumber <1 || deckNumber > 8){
            throw new DeckException(DECK_EXCEPTION);
        }

        for (int i = 0; i < deckNumber; i++){
            for (Rank rank : Rank.values()){
                for (Suit suit : Suit.values()){
                    deck.add(new Card(suit, rank));
                }
            }
        }
        Collections.shuffle(deck);
    }

    public int getCardCount(){
        return this.deck.size();
    }

    public Card dealCard(){
        return this.deck.pop();
    }
}
