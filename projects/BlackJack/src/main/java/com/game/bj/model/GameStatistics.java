package com.game.bj.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class GameStatistics {

    static final String PLANNED_GAMES_MESSAGE = "Number of games must be positive";

    private final int plannedGames;
    private int playedGames;
    private int wins;
    private int draws;
    private int losses;

    public static GameStatistics of(int plannedGames) {
        if (plannedGames <= 0) {
            throw new IllegalArgumentException(PLANNED_GAMES_MESSAGE);
        }
        return new GameStatistics(plannedGames);
    }

    public void record(@NonNull GameResult result) {
        playedGames++;
        switch (result) {
            case PLAYER -> wins++;
            case DRAW -> draws++;
            case COMPUTER, LOSE -> losses++;
        }
    }
}
