package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;

import java.util.List;

/**
 * Service interface defining all banking operations.
 *
 * Demonstrates ABSTRACTION — the caller interacts with this
 * contract without knowing the implementation details.
 */
public interface BankService {

    /** Create and register a new account. */
    Account createSavingsAccount(String name, String email, String phone,
                                  String address, double initialDeposit);

    /** Deposit money into an account. */
    void deposit(String accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException;

    /** Withdraw money from an account. */
    void withdraw(String accountNumber, double amount)
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException;

    /** Transfer money between two accounts. */
    void transfer(String fromAccount, String toAccount, double amount)
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException;

    /** Retrieve an account by its number. */
    Account getAccount(String accountNumber)
            throws AccountNotFoundException;

    /** Search accounts by customer name (partial match). */
    List<Account> searchByName(String name);

    /** Return all registered accounts. */
    List<Account> getAllAccounts();

    /** Close (deactivate) an account. */
    void closeAccount(String accountNumber)
            throws AccountNotFoundException;

    /** Calculate and display interest for an account. */
    double calculateInterest(String accountNumber)
            throws AccountNotFoundException;
}
