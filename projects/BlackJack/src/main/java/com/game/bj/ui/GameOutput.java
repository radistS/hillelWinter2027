package com.game.bj.ui;

import com.game.bj.model.Amount;
import com.game.bj.model.GameResult;
import com.game.bj.model.GameStatistics;
import com.game.bj.model.Hand;

public interface GameOutput {

    void showTitle();

    void showWelcome(String playerName);

    void showRoundHeader(int roundNumber, int totalRounds);

    void showHand(String ownerName, Hand hand, int score);

    void showResult(GameResult result);

    void showSummary(GameStatistics statistics);

    void showBalance(Amount amount);

    void showGoodbye();
}
