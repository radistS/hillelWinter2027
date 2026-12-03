package com.game.bj.game;

import static com.game.bj.config.GameRules.BLACKJACK;
import static com.game.bj.config.GameRules.INITIAL_HAND_SIZE;

import com.game.bj.deck.Deck;
import com.game.bj.model.Hand;
import com.game.bj.model.Player;
import com.game.bj.rules.ScoreCalculator;
import com.game.bj.ui.GameInput;
import com.game.bj.ui.GameOutput;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Player gets two cards and then takes more cards until the player stops or reaches 21 or more.
 */
@RequiredArgsConstructor
public class PlayerTurn {

    static final String NEXT_CARD_QUESTION = "Next card ...";

    @NonNull
    private final ScoreCalculator scoreCalculator;
    @NonNull
    private final GameInput input;
    @NonNull
    private final GameOutput output;

    public void play(Player player, Deck deck) {
        Hand hand = player.getHand();
        for (int i = 0; i < INITIAL_HAND_SIZE; i++) {
            hand.add(deck.dealCard());
        }

        while (true) {
            int score = scoreCalculator.calculate(hand);
            output.showHand(player.getName(), hand, score);
            if (score >= BLACKJACK || !input.askYesNo(NEXT_CARD_QUESTION)) {
                return;
            }
            hand.add(deck.dealCard());
        }
    }
}
