package com.bank.exception;

/**
 * Thrown when a withdrawal or transfer exceeds available funds.
 */
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
