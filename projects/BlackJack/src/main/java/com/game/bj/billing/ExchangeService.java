package com.game.bj.billing;

import com.game.bj.model.Currency;
import java.math.BigDecimal;
import java.math.BigInteger;

public interface ExchangeService {
     BigInteger toPoint(long amount, Currency currency);
     BigInteger toFiat(BigInteger amount, Currency currency);

}
