package com.game.bj.exception;

import lombok.experimental.StandardException;

@StandardException
public class NotEnoughtMoneyException extends RuntimeException {

    public NotEnoughtMoneyException(String message) {
        super(message);
    }
}
