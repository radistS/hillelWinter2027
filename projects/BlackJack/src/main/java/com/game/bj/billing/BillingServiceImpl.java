package com.game.bj.billing;

import com.game.bj.exception.NotEnoughtMoneyException;
import com.game.bj.model.Amount;
import com.game.bj.model.GameResult;
import java.math.BigInteger;
import java.util.Scanner;
import lombok.NonNull;

public class BillingServiceImpl implements BillingService {
    /*
    start balance == 100
    1 - bet 25 -> WIN  -> +25 >>> amount = 125
    2 - bet 25 -> LOSE -> -25 >>> amount = 100 (125 --> 100)
    3 - bet 25 -> DRAW -> +0  >>> amount = 100 (100 --> 100)
     */

    public void addAmount(Amount amount, BigInteger bet){
        amount.setAmount(amount.getAmount().add(bet));
    }

    public void substractAmount(Amount amount, BigInteger bet){
        amount.setAmount(amount.getAmount().subtract(bet));
    }

    public int validateAmount(Amount amount, BigInteger bet){
        if(amount.getAmount().compareTo(BigInteger.ZERO) <= 0){
            throw new NotEnoughtMoneyException("Game over... RIP");
        }

        Scanner sc = new Scanner(System.in);
        if (bet.compareTo(amount.getAmount()) > 0){
            try {
                System.out.printf("You can put %s points. Continue [Y/N]%n", amount.getAmount());
                String input = sc.nextLine();
                if (!input.equalsIgnoreCase("y")){
                    System.out.printf("Please put your bat less than %s points %n", amount.getAmount());
                    bet = sc.nextBigInteger();
                    sc.nextLine();
                    validateAmount(amount, bet);
                } else {
                    bet = amount.getAmount();
                }
            } catch (NumberFormatException e){
            }
        }
        return bet.intValue();
    };

    public void updateAmount(@NonNull GameResult result, Amount amount, BigInteger bet) {
        switch (result) {
            case PLAYER -> addAmount(amount, bet);
            case COMPUTER, LOSE -> substractAmount(amount, bet);
        }
    }

}
