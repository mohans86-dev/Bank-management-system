package com.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Immutable record of a single account transaction.
 * Demonstrates ENCAPSULATION: fields are private-final with
 * getter-only access — no setters, ensuring immutability.
 */
public class Transaction {

    // ── Encapsulated, immutable fields ───────────────────────────────
    private final String transactionId;
    private final String type;          // DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT, INTEREST
    private final double amount;
    private final double balanceAfter;
    private final String description;
    private final LocalDateTime timestamp;

    private static int counter = 1000;

    // ── Constructor ──────────────────────────────────────────────────
    public Transaction(String type, double amount, double balanceAfter,
                       String description) {
        this.transactionId = "TXN" + (++counter);
        this.type          = type;
        this.amount        = amount;
        this.balanceAfter  = balanceAfter;
        this.description   = description;
        this.timestamp     = LocalDateTime.now();
    }

    // ── Getters only (immutable) ─────────────────────────────────────
    public String        getTransactionId() { return transactionId; }
    public String        getType()          { return type; }
    public double        getAmount()        { return amount; }
    public double        getBalanceAfter()  { return balanceAfter; }
    public String        getDescription()   { return description; }
    public LocalDateTime getTimestamp()      { return timestamp; }

    // ── Display helper ───────────────────────────────────────────────
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format("| %-8s | %-14s | %12.2f | %12.2f | %-26s | %s |",
                transactionId, type, amount, balanceAfter, description,
                timestamp.format(fmt));
    }
}
