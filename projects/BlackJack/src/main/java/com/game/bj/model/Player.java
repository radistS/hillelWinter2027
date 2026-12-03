package com.game.bj.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Player {

    @NonNull
    private final String name;
    private final Amount amount;
    private final Hand hand = new Hand();
}
