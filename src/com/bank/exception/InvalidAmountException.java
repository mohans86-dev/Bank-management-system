package com.bank.exception;

/**
 * Thrown when a monetary amount is zero, negative, or otherwise invalid.
 */
public class InvalidAmountException extends Exception {

    public InvalidAmountException(String message) {
        super(message);
    }
}
