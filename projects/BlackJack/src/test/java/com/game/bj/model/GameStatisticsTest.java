package com.game.bj.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GameStatisticsTest {

    @Test
    void record_countsEveryResult() {
        GameStatistics stats = GameStatistics.of(5);
        stats.record(GameResult.PLAYER);
        stats.record(GameResult.PLAYER);
        stats.record(GameResult.DRAW);
        stats.record(GameResult.COMPUTER);
        stats.record(GameResult.LOSE);

        assertEquals(5, stats.getPlannedGames());
        assertEquals(5, stats.getPlayedGames());
        assertEquals(2, stats.getWins());
        assertEquals(1, stats.getDraws());
        assertEquals(2, stats.getLosses());
    }


    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void nonPositivePlannedGames_throws(int plannedGames) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GameStatistics.of(plannedGames));
        assertEquals(GameStatistics.PLANNED_GAMES_MESSAGE, e.getMessage());
    }

    @Test
    void recordNull_throwsNpe() {
        assertThrows(NullPointerException.class, () -> GameStatistics.of(1).record(null));
    }
}
