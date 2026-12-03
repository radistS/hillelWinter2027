package com.game.bj.ui;

import com.game.bj.model.Amount;

public interface GameInput {

    String askName();

    Amount createAmount(String local );

    int putBet(Amount amount);

    int askNumberOfGames();

    boolean askYesNo(String question);
}
