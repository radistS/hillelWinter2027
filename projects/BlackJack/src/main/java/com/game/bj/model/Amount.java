package com.game.bj.model;

import java.math.BigInteger;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Amount {

    private BigInteger amount;
    private Currency currency;

    public Amount(BigInteger amount) {
        this.amount = amount;
        this.currency = Currency.POINT;
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}
