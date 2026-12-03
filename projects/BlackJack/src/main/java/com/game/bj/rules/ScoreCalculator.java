package com.game.bj.rules;

import com.game.bj.model.Hand;

public interface ScoreCalculator {

    int calculate(Hand hand);
}
