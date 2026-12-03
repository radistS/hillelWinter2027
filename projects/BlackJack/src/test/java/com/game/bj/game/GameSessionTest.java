package com.game.bj.game;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.game.bj.deck.Deck;
import com.game.bj.deck.DeckFactory;
import com.game.bj.model.GameResult;
import com.game.bj.model.GameStatistics;
import com.game.bj.model.Player;
import com.game.bj.ui.GameInput;
import com.game.bj.ui.GameOutput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class GameSessionTest {

    private GameRound round;
    private DeckFactory deckFactory;
    private GameInput input;
    private GameOutput output;
    private GameSession session;

    @BeforeEach
    void setUp() {
        round = mock(GameRound.class);
        deckFactory = mock(DeckFactory.class);
        input = mock(GameInput.class);
        output = mock(GameOutput.class);
        session = new GameSession(round, deckFactory, input, output);

        when(input.askName()).thenReturn("Bob");
        when(deckFactory.create()).thenAnswer(inv -> mock(Deck.class));
    }

    @Test
    void playsAllGames_andDoesNotAskAfterLastOne() {
        when(input.askNumberOfGames()).thenReturn(3);
        when(input.askYesNo(GameSession.NEXT_GAME_QUESTION)).thenReturn(true);
        when(round.play(any(), any(), any()))
                .thenReturn(GameResult.PLAYER, GameResult.DRAW, GameResult.COMPUTER);

        GameStatistics stats = session.start();

        assertEquals(3, stats.getPlayedGames());
        assertEquals(1, stats.getWins());
        assertEquals(1, stats.getDraws());
        assertEquals(1, stats.getLosses());
        verify(input, times(2)).askYesNo(GameSession.NEXT_GAME_QUESTION);
        verify(deckFactory, times(3)).create();
        verify(output).showWelcome("Bob");
        verify(output).showRoundHeader(3, 3);
        verify(output).showSummary(stats);
        verify(output).showGoodbye();
    }

    @Test
    void stopsWhenPlayerDoesNotWantNextGame() {
        when(input.askNumberOfGames()).thenReturn(5);
        when(input.askYesNo(anyString())).thenReturn(false);
        when(round.play(any(), any(), any())).thenReturn(GameResult.PLAYER);

        GameStatistics stats = session.start();

        assertEquals(1, stats.getPlayedGames());
        assertEquals(5, stats.getPlannedGames());
        verify(round, times(1)).play(any(), any(), any());
    }

    @Test
    void passesPlayerAndComputerDealerToRound() {
        when(input.askNumberOfGames()).thenReturn(1);
        when(round.play(any(), any(), any())).thenReturn(GameResult.DRAW);

        session.start();

        ArgumentCaptor<Player> playerCaptor = ArgumentCaptor.forClass(Player.class);
        ArgumentCaptor<Player> dealerCaptor = ArgumentCaptor.forClass(Player.class);
        verify(round).play(playerCaptor.capture(), dealerCaptor.capture(), any());
        assertEquals("Bob", playerCaptor.getValue().getName());
        assertEquals("Computer", dealerCaptor.getValue().getName());
        verify(input, never()).askYesNo(anyString());
    }
}
