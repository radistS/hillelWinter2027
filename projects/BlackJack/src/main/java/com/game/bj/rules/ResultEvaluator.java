package com.game.bj.rules;

import com.game.bj.model.GameResult;

public interface ResultEvaluator {

    GameResult evaluate(int playerScore, int computerScore);
}
