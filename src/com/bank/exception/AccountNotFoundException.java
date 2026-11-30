package com.bank.exception;

/**
 * Thrown when no account matches the given account number.
 */
public class AccountNotFoundException extends Exception {

    public AccountNotFoundException(String message) {
        super(message);
    }
}
