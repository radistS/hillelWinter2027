package com.game.bj.ui;

import com.game.bj.billing.BillingService;
import com.game.bj.billing.ExchangeService;
import com.game.bj.billing.ExchangeServiseImpl;
import com.game.bj.model.Amount;
import com.game.bj.model.Currency;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Scanner;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConsoleInput implements GameInput {

    private static final String YES = "Y";
    private static final String NO = "N";

    @NonNull
    private final Scanner scanner;
    @NonNull
    private final PrintStream out;
    @NonNull
    private final BillingService billingService;
    @NonNull
    private final GameOutput gameOutput;

    @Override
    public String askName() {
        while (true) {
            out.println("Please enter your name...");
            String name = readLine();
            if (!name.isEmpty()) {
                return name;
            }
            out.println("Name must not be empty");
        }
    }

    @Override
    public Amount createAmount(String local ) {
        ExchangeService es = new ExchangeServiseImpl();
        while (true) {
            out.println("Please enter amount in " + local + "...");
            try {
                int number = Integer.parseInt(readLine());
                if (number > 0) {
                    Amount amount = new Amount(es.toPoint(number, Currency.valueOf(local)));
                    gameOutput.showBalance(amount);
                    return amount;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the error message below
            }
            out.println("Number of games must be a positive integer");
        }
    }


    @Override
    public int putBet(Amount amount) {
        while (true) {
            out.println("Please enter your bet...");
            gameOutput.showBalance(amount);
            try {
                int bet = Integer.parseInt(readLine());
                if (bet > 0) {
                    return billingService.validateAmount(amount, BigInteger.valueOf(bet));
                }
            } catch (NumberFormatException ignored) {
                // fall through to the error message below
            }
            out.println("Number of games must be a positive integer");
        }
    }

    @Override
    public int askNumberOfGames() {
        while (true) {
            out.println("Please enter number of games...");
            try {
                int number = Integer.parseInt(readLine());
                if (number > 0) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the error message below
            }
            out.println("Number of games must be a positive integer");
        }
    }

    @Override
    public boolean askYesNo(String question) {
        while (true) {
            out.println(question + " [Y/N]");
            String answer = readLine().toUpperCase();
            if (YES.equals(answer)) {
                return true;
            }
            if (NO.equals(answer)) {
                return false;
            }
            out.println("Please answer Y or N");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input stream is closed");
        }
        return scanner.nextLine().trim();
    }
}
