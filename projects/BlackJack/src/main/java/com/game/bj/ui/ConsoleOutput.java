package com.game.bj.ui;

import com.game.bj.model.Amount;
import com.game.bj.model.GameResult;
import com.game.bj.model.GameStatistics;
import com.game.bj.model.Hand;
import com.game.bj.model.Player;
import java.io.PrintStream;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConsoleOutput implements GameOutput {

    static final String VERSION = "v.0.0.2";

    @NonNull
    private final PrintStream out;

    @Override
    public void showTitle() {
        out.println("Black Jack 2026 ... " + VERSION);
    }

    @Override
    public void showWelcome(String playerName) {
        out.printf("Welcome %s to the game ...%n", playerName);
    }

    @Override
    public void showRoundHeader(int roundNumber, int totalRounds) {
        out.println("-------------->>>>");
        out.printf("Game %d of %d%n", roundNumber, totalRounds);
    }

    @Override
    public void showHand(String ownerName, Hand hand, int score) {
        out.printf("%s hand : %s >>>> score : %d%n", ownerName, hand, score);
    }

    @Override
    public void showResult(GameResult result) {
        out.println("Result: " + result);
    }

    @Override
    public void showBalance(Amount amount) {
        out.printf("Current balance %s %s %n", amount.getAmount(), amount.getCurrency());
    }

    @Override
    public void showSummary(GameStatistics statistics) {
        out.printf("Total game result: wins %d, draws %d, losses %d from %d played (planned %d)%n",
                statistics.getWins(),
                statistics.getDraws(),
                statistics.getLosses(),
                statistics.getPlayedGames(),
                statistics.getPlannedGames());
    }

    @Override
    public void showGoodbye() {
        out.println("The end");
    }
}
