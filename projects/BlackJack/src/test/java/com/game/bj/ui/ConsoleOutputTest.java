package com.game.bj.ui;

import static com.game.bj.TestCards.hand;
import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.model.GameResult;
import com.game.bj.model.GameStatistics;
import com.game.bj.model.Rank;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class ConsoleOutputTest {

    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private final GameOutput output = new ConsoleOutput(new PrintStream(buffer, true));

    private String printed() {
        return buffer.toString();
    }

    @Test
    void showTitle() {
        output.showTitle();
        assertTrue(printed().contains("Black Jack 2026"));
    }

    @Test
    void showWelcome() {
        output.showWelcome("Bob");
        assertTrue(printed().contains("Welcome Bob to the game"));
    }

    @Test
    void showRoundHeader() {
        output.showRoundHeader(2, 5);
        assertTrue(printed().contains("Game 2 of 5"));
    }

    @Test
    void showHand() {
        output.showHand("Bob", hand(Rank.Ace, Rank.King), 21);
        assertTrue(printed().contains("Bob hand : [A♥, K♥] >>>> score : 21"));
    }

    @Test
    void showResult() {
        output.showResult(GameResult.DRAW);
        assertTrue(printed().contains("Result: DRAW"));
    }

    @Test
    void showSummary() {
        GameStatistics stats = GameStatistics.of(3);
        stats.record(GameResult.PLAYER);
        stats.record(GameResult.COMPUTER);
        output.showSummary(stats);
        assertTrue(printed().contains("wins 1, draws 0, losses 1 from 2 played (planned 3)"));
    }

    @Test
    void showGoodbye() {
        output.showGoodbye();
        assertTrue(printed().contains("The end"));
    }

    @Test
    void nullStream_throwsNpe() {
        assertThrows(NullPointerException.class, () -> new ConsoleOutput(null));
    }
}
