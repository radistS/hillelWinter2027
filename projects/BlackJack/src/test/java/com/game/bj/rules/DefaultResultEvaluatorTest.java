package com.game.bj.rules;

import static org.junit.jupiter.api.Assertions.*;

import com.game.bj.model.GameResult;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DefaultResultEvaluatorTest {

    private final ResultEvaluator evaluator = new DefaultResultEvaluator();

    @ParameterizedTest(name = "player={0}, computer={1} -> {2}")
    @CsvSource({
            // both bust
            "22, 22, LOSE",
            "25, 30, LOSE",
            "30, 22, LOSE",
            // only computer busts
            "21, 22, PLAYER",
            "10, 25, PLAYER",
            "2, 30, PLAYER",
            // only player busts
            "22, 21, COMPUTER",
            "25, 10, COMPUTER",
            "30, 2, COMPUTER",
            // nobody busts, player higher
            "21, 20, PLAYER",
            "20, 19, PLAYER",
            "18, 2, PLAYER",
            // nobody busts, computer higher
            "20, 21, COMPUTER",
            "19, 20, COMPUTER",
            "2, 18, COMPUTER",
            // draw
            "21, 21, DRAW",
            "17, 17, DRAW",
            "0, 0, DRAW"
    })
    void evaluate(int playerScore, int computerScore, GameResult expected) {
        assertEquals(expected, evaluator.evaluate(playerScore, computerScore));
    }
}
