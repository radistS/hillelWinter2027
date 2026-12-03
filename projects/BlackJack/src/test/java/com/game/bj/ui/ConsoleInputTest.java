package com.game.bj.ui;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class ConsoleInputTest {

    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    private ConsoleInput input(String text) {
        return new ConsoleInput(new Scanner(text), new PrintStream(buffer, true));
    }

    @Test
    void askName_skipsEmptyLines_andTrims() {
        assertEquals("Bob", input("\n   \n  Bob  \n").askName());
        assertTrue(buffer.toString().contains("Name must not be empty"));
    }

    @Test
    void askNumberOfGames_repeatsUntilPositiveNumber() {
        assertEquals(3, input("abc\n0\n-2\n3\n").askNumberOfGames());
        assertTrue(buffer.toString().contains("Number of games must be a positive integer"));
    }

    @Test
    void askYesNo_acceptsLowerCase() {
        assertTrue(input("y\n").askYesNo("Q?"));
        assertFalse(input("n\n").askYesNo("Q?"));
        assertTrue(buffer.toString().contains("Q? [Y/N]"));
    }

    @Test
    void askYesNo_repeatsOnInvalidAnswer() {
        assertFalse(input("maybe\n\nN\n").askYesNo("Q?"));
        assertTrue(buffer.toString().contains("Please answer Y or N"));
    }

    @Test
    void closedInput_throws() {
        assertThrows(IllegalStateException.class, () -> input("").askName());
    }

    @Test
    void nullArguments_throwNpe() {
        assertThrows(NullPointerException.class, () -> new ConsoleInput(null, System.out));
        assertThrows(NullPointerException.class, () -> new ConsoleInput(new Scanner(""), null));
    }
}
