package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.model.SavingsAccount;
import com.bank.util.AccountNumberGenerator;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Concrete implementation of BankService.
 *
 * Demonstrates:
 *   ABSTRACTION   → implements the BankService interface
 *   POLYMORPHISM  → Account reference used for different subtypes;
 *                   calculateInterest() dispatches to the actual type
 *   ENCAPSULATION → internal Map is private; only service methods
 *                   expose controlled access
 */
public class BankServiceImpl implements BankService {

    // ── Encapsulated data store ──────────────────────────────────────
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int customerSequence = 0;

    // ══════════════════════════════════════════════════════════════════
    //  ACCOUNT CREATION
    // ══════════════════════════════════════════════════════════════════

    @Override
    public Account createSavingsAccount(String name, String email,
                                         String phone, String address,
                                         double initialDeposit) {
        if (initialDeposit < 1000)
            throw new IllegalArgumentException(
                    "Savings account requires minimum Rs.1,000 initial deposit.");

        Customer customer = newCustomer(name, email, phone, address);
        String accNo = AccountNumberGenerator.generate("SA");
        SavingsAccount account =
                new SavingsAccount(accNo, customer, initialDeposit);
        accounts.put(accNo, account);
        return account;
    }

    // ══════════════════════════════════════════════════════════════════
    //  TRANSACTIONS
    // ══════════════════════════════════════════════════════════════════

    @Override
    public void deposit(String accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException {
        Account account = findActiveAccount(accountNumber);
        account.deposit(amount);       // polymorphic call
        System.out.printf("  Rs.%.2f deposited successfully. New balance: Rs.%.2f%n",
                amount, account.getBalance());
    }

    @Override
    public void withdraw(String accountNumber, double amount)
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException {
        Account account = findActiveAccount(accountNumber);
        account.withdraw(amount);      // polymorphic — dispatches to subclass
        System.out.printf("  Rs.%.2f withdrawn successfully. New balance: Rs.%.2f%n",
                amount, account.getBalance());
    }

    @Override
    public void transfer(String fromAccNo, String toAccNo, double amount)
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException {
        if (fromAccNo.equals(toAccNo))
            throw new InvalidAmountException(
                    "Cannot transfer to the same account.");

        Account from = findActiveAccount(fromAccNo);
        Account to   = findActiveAccount(toAccNo);

        // Withdraw from source (may throw if insufficient)
        from.withdraw(amount);

        // Deposit into target — use the overloaded method (compile-time polymorphism)
        to.deposit(amount, "Transfer from " + fromAccNo);

        // Log outgoing transfer description on source account
        // (the withdraw already logged a "Cash withdrawal", so we add a note)
        System.out.printf("  Rs.%.2f transferred from %s to %s.%n",
                amount, fromAccNo, toAccNo);
        System.out.printf("  Sender balance  : Rs.%.2f%n", from.getBalance());
        System.out.printf("  Receiver balance: Rs.%.2f%n", to.getBalance());
    }

    // ══════════════════════════════════════════════════════════════════
    //  QUERIES
    // ══════════════════════════════════════════════════════════════════

    @Override
    public Account getAccount(String accountNumber)
            throws AccountNotFoundException {
        Account account = accounts.get(accountNumber);
        if (account == null)
            throw new AccountNotFoundException(
                    "No account found with number: " + accountNumber);
        return account;
    }

    @Override
    public List<Account> searchByName(String name) {
        String lowerName = name.toLowerCase();
        return accounts.values().stream()
                .filter(a -> a.getCustomer().getName()
                              .toLowerCase().contains(lowerName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    // ══════════════════════════════════════════════════════════════════
    //  ACCOUNT MANAGEMENT
    // ══════════════════════════════════════════════════════════════════

    @Override
    public void closeAccount(String accountNumber)
            throws AccountNotFoundException {
        Account account = getAccount(accountNumber);
        if (!account.isActive()) {
            System.out.println("  Account is already closed.");
            return;
        }
        account.setActive(false);
        System.out.printf("  Account %s closed successfully. " +
                "Final balance: Rs.%.2f%n",
                accountNumber, account.getBalance());
    }

    @Override
    public double calculateInterest(String accountNumber)
            throws AccountNotFoundException {
        Account account = findActiveAccount(accountNumber);

        // Polymorphic dispatch — the actual subclass method runs
        double interest = account.calculateInterest();

        System.out.printf("  Account Type    : %s%n", account.getAccountType());
        System.out.printf("  Current Balance : Rs.%,.2f%n", account.getBalance());
        System.out.printf("  Calculated Interest : Rs.%,.2f%n", interest);

        if (account instanceof SavingsAccount sa) {
            System.out.printf("  Interest Rate   : %.1f%% p.a.%n", sa.getInterestRate());
        }
        return interest;
    }

    // ══════════════════════════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════════════════════════

    private Account findActiveAccount(String accountNumber)
            throws AccountNotFoundException {
        Account account = getAccount(accountNumber);
        if (!account.isActive())
            throw new AccountNotFoundException(
                    "Account " + accountNumber + " is closed.");
        return account;
    }

    private Customer newCustomer(String name, String email,
                                  String phone, String address) {
        customerSequence++;
        String id = "CUST" + String.format("%06d", customerSequence);
        return new Customer(id, name, email, phone, address);
    }
}
