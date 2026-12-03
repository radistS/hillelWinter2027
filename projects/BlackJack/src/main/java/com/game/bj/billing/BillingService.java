package com.game.bj.billing;

import com.game.bj.model.Amount;
import com.game.bj.model.GameResult;
import java.math.BigInteger;
import lombok.NonNull;

public interface BillingService {

    void addAmount(Amount amount, BigInteger bet);

    void substractAmount(Amount amount, BigInteger bet);

    int validateAmount(Amount amount, BigInteger bet);
    void updateAmount(@NonNull GameResult result, Amount amount, BigInteger bet);

}
