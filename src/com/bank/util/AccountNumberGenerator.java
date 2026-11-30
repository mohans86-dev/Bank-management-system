package com.bank.util;

/**
 * Utility class that generates unique account numbers.
 * Encapsulation: the counter is hidden; only the generated
 * number is exposed.
 */
public final class AccountNumberGenerator {

    private static long sequence = 1000_0000_0000L;   // 12-digit series

    private AccountNumberGenerator() { }              // prevent instantiation

    /**
     * Generates the next unique account number.
     * @param prefix  account-type prefix (SA, CA, FD)
     * @return a string like "SA100000000001"
     */
    public static synchronized String generate(String prefix) {
        sequence++;
        return prefix + sequence;
    }
}
