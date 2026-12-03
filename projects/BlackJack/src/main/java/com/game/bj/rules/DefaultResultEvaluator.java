package com.game.bj.rules;

import static com.game.bj.config.GameRules.BLACKJACK;

import com.game.bj.model.GameResult;

public class DefaultResultEvaluator implements ResultEvaluator {

    @Override
    public GameResult evaluate(int playerScore, int computerScore) {
        boolean playerBust = isBust(playerScore);
        boolean computerBust = isBust(computerScore);

        if (playerBust && computerBust) {
            return GameResult.LOSE;
        }
        if (computerBust) {
            return GameResult.PLAYER;
        }
        if (playerBust) {
            return GameResult.COMPUTER;
        }
        if (playerScore == computerScore) {
            return GameResult.DRAW;
        }
        return playerScore > computerScore ? GameResult.PLAYER : GameResult.COMPUTER;
    }

    private boolean isBust(int score) {
        return score > BLACKJACK;
    }
}
