package com.game.bj.billing;

import com.game.bj.model.Currency;
import java.math.BigInteger;

public class ExchangeServiseImpl implements ExchangeService{
    public BigInteger toPoint(long amount, Currency currency){
        return BigInteger.valueOf(amount * currency.getPoint());
    }

    public BigInteger toFiat(BigInteger amount, Currency currency){
        return amount.divide(BigInteger.valueOf(currency.getPoint()));
    }

}
