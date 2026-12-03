package com.game.bj.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    void newPlayer_hasNameAndEmptyHand() {
        Player player = new Player("Bob");
        assertEquals("Bob", player.getName());
        assertTrue(player.getHand().isEmpty());
    }

    @Test
    void nullName_throwsNpe() {
        assertThrows(NullPointerException.class, () -> new Player(null));
    }
}
