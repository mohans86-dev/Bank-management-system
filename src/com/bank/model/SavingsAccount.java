package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;

/**
 * Savings Account — earns interest, enforces minimum balance.
 *
 * OOP Principles demonstrated:
 *   INHERITANCE   → extends Account
 *   POLYMORPHISM  → overrides calculateInterest(), getAccountType(),
 *                   getMinimumBalance(), getAccountRules(), withdraw()
 */
public class SavingsAccount extends Account {

    private static final double INTEREST_RATE    = 4.0;   // 4 % p.a.
    private static final double MIN_BALANCE      = 1000.0;
    private static final double DAILY_WITHDRAWAL = 25000.0;

    private double todayWithdrawn;   // tracks daily withdrawal limit

    // ── Constructor ──────────────────────────────────────────────────
    public SavingsAccount(String accountNumber, Customer customer,
                          double initialDeposit) {
        super(accountNumber, customer, initialDeposit);
        this.todayWithdrawn = 0;
    }

    // ══════════════════════════════════════════════════════════════════
    //  OVERRIDDEN METHODS — Runtime Polymorphism
    // ══════════════════════════════════════════════════════════════════

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE / 100.0;
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }

    @Override
    public double getMinimumBalance() {
        return MIN_BALANCE;
    }

    @Override
    public String getAccountRules() {
        return String.format(
                "Interest Rate: %.1f%% p.a. | Min Balance: Rs.%.0f | " +
                "Daily Withdrawal Limit: Rs.%.0f",
                INTEREST_RATE, MIN_BALANCE, DAILY_WITHDRAWAL);
    }

    /**
     * Overridden withdraw adds a daily-withdrawal-limit check.
     */
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException, InvalidAmountException {
        if (todayWithdrawn + amount > DAILY_WITHDRAWAL)
            throw new InsufficientFundsException(
                    String.format("Daily withdrawal limit (Rs.%.0f) exceeded. " +
                            "Already withdrawn today: Rs.%.2f",
                            DAILY_WITHDRAWAL, todayWithdrawn));
        super.withdraw(amount);          // delegate core logic to parent
        todayWithdrawn += amount;
    }

    // ── Additional behaviour ─────────────────────────────────────────
    public void resetDailyLimit() { todayWithdrawn = 0; }

    public double getInterestRate()       { return INTEREST_RATE; }
    public double getDailyWithdrawalLimit() { return DAILY_WITHDRAWAL; }
}
