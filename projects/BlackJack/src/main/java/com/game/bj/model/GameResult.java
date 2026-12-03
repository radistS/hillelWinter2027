package com.game.bj.model;

public enum GameResult {
    /** Computer wins: computer is not bust and has a higher score, or only the player is bust. */
    COMPUTER,
    /** Player wins: player is not bust and has a higher score, or only the computer is bust. */
    PLAYER,
    /** Equal scores, nobody is bust. */
    DRAW,
    /** Both are bust. */
    LOSE
}
