package com.bank.model;

import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class for all bank accounts.
 *
 * OOP Principles demonstrated:
 *   ABSTRACTION  → abstract methods that subclasses must implement
 *   ENCAPSULATION → private fields with controlled access
 */
public abstract class Account {

    // ── Encapsulated fields ──────────────────────────────────────────
    private final String accountNumber;
    private final Customer customer;
    private double balance;
    private final LocalDateTime createdDate;
    private boolean active;
    private final List<Transaction> transactionHistory;

    // ── Constructor ──────────────────────────────────────────────────
    protected Account(String accountNumber, Customer customer,
                      double initialDeposit) {
        this.accountNumber      = accountNumber;
        this.customer           = customer;
        this.balance            = initialDeposit;
        this.createdDate        = LocalDateTime.now();
        this.active             = true;
        this.transactionHistory = new ArrayList<>();

        logTransaction("OPENING", initialDeposit,
                "Account opened with initial deposit");
    }

    // ══════════════════════════════════════════════════════════════════
    //  ABSTRACT METHODS — Abstraction
    // ══════════════════════════════════════════════════════════════════
    /** Returns annual interest calculated on the current balance. */
    public abstract double calculateInterest();

    /** Returns the human-readable account type name. */
    public abstract String getAccountType();

    /** Returns the minimum balance required for this account type. */
    public abstract double getMinimumBalance();

    /** Returns a summary of account-type-specific rules. */
    public abstract String getAccountRules();

    // ══════════════════════════════════════════════════════════════════
    //  CONCRETE METHODS — may be overridden (Polymorphism)
    // ══════════════════════════════════════════════════════════════════

    /**
     * Deposits money into the account.
     * Compile-time polymorphism (overloading): see the two-arg variant.
     */
    public void deposit(double amount) throws InvalidAmountException {
        deposit(amount, "Cash deposit");
    }

    /** Overloaded deposit with a custom description. */
    public void deposit(double amount, String description)
            throws InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException(
                    "Deposit amount must be positive. Given: " + amount);
        this.balance += amount;
        logTransaction("DEPOSIT", amount, description);
    }

    /**
     * Withdraws money from the account.
     * Subclasses may override for custom rules (e.g., overdraft).
     */
    public void withdraw(double amount)
            throws InsufficientFundsException, InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException(
                    "Withdrawal amount must be positive. Given: " + amount);
        if (amount > balance)
            throw new InsufficientFundsException(
                    String.format("Insufficient funds. Available: %.2f, " +
                            "Requested: %.2f", balance, amount));
        if (balance - amount < getMinimumBalance())
            throw new InsufficientFundsException(
                    String.format("Withdrawal would breach minimum balance " +
                            "of %.2f. Available for withdrawal: %.2f",
                            getMinimumBalance(),
                            balance - getMinimumBalance()));
        this.balance -= amount;
        logTransaction("WITHDRAWAL", amount, "Cash withdrawal");
    }

    // ── Transaction logging ──────────────────────────────────────────
    protected void logTransaction(String type, double amount,
                                  String description) {
        transactionHistory.add(
                new Transaction(type, amount, balance, description));
    }

    // ── Getters (Encapsulation) ──────────────────────────────────────
    public String        getAccountNumber()      { return accountNumber; }
    public Customer      getCustomer()           { return customer; }
    public double        getBalance()            { return balance; }
    public LocalDateTime getCreatedDate()        { return createdDate; }
    public boolean       isActive()              { return active; }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    // ── Controlled setters ───────────────────────────────────────────
    protected void setBalance(double balance)     { this.balance = balance; }
    public    void setActive(boolean active)      { this.active = active; }

    // ── Display ──────────────────────────────────────────────────────
    public void displayAccountDetails() {
        DateTimeFormatter fmt =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String border = "+" + "-".repeat(50) + "+";
        System.out.println(border);
        System.out.printf("| %-48s |%n", "ACCOUNT DETAILS");
        System.out.println(border);
        System.out.printf("| %-20s : %-25s |%n", "Account Number", accountNumber);
        System.out.printf("| %-20s : %-25s |%n", "Account Type", getAccountType());
        System.out.printf("| %-20s : %-25s |%n", "Customer Name", customer.getName());
        System.out.printf("| %-20s : %-25s |%n", "Customer ID", customer.getCustomerId());
        System.out.printf("| %-20s : %-25s |%n", "Email", customer.getEmail());
        System.out.printf("| %-20s : %-25s |%n", "Phone", customer.getPhone());
        System.out.printf("| %-20s : %-25s |%n", "Address", customer.getAddress());
        System.out.printf("| %-20s : Rs.%-22.2f |%n", "Balance", balance);
        System.out.printf("| %-20s : Rs.%-22.2f |%n", "Min. Balance", getMinimumBalance());
        System.out.printf("| %-20s : %-25s |%n", "Status", active ? "ACTIVE" : "CLOSED");
        System.out.printf("| %-20s : %-25s |%n", "Opened On", createdDate.format(fmt));
        System.out.println(border);
        System.out.println("  Rules: " + getAccountRules());
        System.out.println();
    }

    /** Polymorphism — overridden toString(). */
    @Override
    public String toString() {
        return String.format("| %-14s | %-20s | %-15s | Rs.%,12.2f | %-6s |",
                accountNumber, customer.getName(), getAccountType(),
                balance, active ? "ACTIVE" : "CLOSED");
    }
}
