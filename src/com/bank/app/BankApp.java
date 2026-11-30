package com.bank.app;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.service.BankService;
import com.bank.service.BankServiceImpl;

import java.util.List;
import java.util.Scanner;

/**
 * Banking Management System — CLI entry point.
 *
 * This menu-driven application demonstrates all four OOP pillars:
 *   1. ENCAPSULATION  — private fields, validated setters, immutable records
 *   2. INHERITANCE    — SavingsAccount extends the abstract Account class
 *   3. POLYMORPHISM   — method overriding (runtime) for interest calculation,
 *                       withdrawal rules; method overloading (compile-time)
 *                       for deposit; toString() overrides
 *   4. ABSTRACTION    — abstract Account class + BankService interface hide
 *                       implementation details from the caller
 *
 * @author  Bank Management System
 * @version 1.0
 */
public class BankApp {

    private static final BankService bank = new BankServiceImpl();
    private static final Scanner     sc   = new Scanner(System.in);

    // ══════════════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        printBanner();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case  1 -> createAccount();
                    case  2 -> depositMoney();
                    case  3 -> withdrawMoney();
                    case  4 -> checkBalance();
                    case  5 -> transferFunds();
                    case  6 -> viewTransactionHistory();
                    case  7 -> calculateInterest();
                    case  8 -> displayAccountDetails();
                    case  9 -> searchAccount();
                    case 10 -> listAllAccounts();
                    case 11 -> closeAccount();
                    case  0 -> {
                        running = false;
                        System.out.println("\n  Thank you for using Java Banking System. Goodbye!\n");
                    }
                    default -> System.out.println("  Invalid choice. Please try again.");
                }
            } catch (AccountNotFoundException | InsufficientFundsException |
                     InvalidAmountException e) {
                System.out.println("  ERROR: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("  VALIDATION ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("  UNEXPECTED ERROR: " + e.getMessage());
            }
        }

        sc.close();
    }

    // ══════════════════════════════════════════════════════════════════
    //  MENU DISPLAY
    // ══════════════════════════════════════════════════════════════════

    private static void printBanner() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║          JAVA  BANKING  MANAGEMENT  SYSTEM                 ║");
        System.out.println("║          ────────────────────────────────                   ║");
        System.out.println("║          Built with Core Java & OOP Principles             ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.println("│            MAIN MENU                     │");
        System.out.println("├──────────────────────────────────────────┤");
        System.out.println("│  1.  Create New Account                  │");
        System.out.println("│  2.  Deposit Money                       │");
        System.out.println("│  3.  Withdraw Money                      │");
        System.out.println("│  4.  Check Balance                       │");
        System.out.println("│  5.  Transfer Funds                      │");
        System.out.println("│  6.  View Transaction History            │");
        System.out.println("│  7.  Calculate Interest                  │");
        System.out.println("│  8.  Display Account Details             │");
        System.out.println("│  9.  Search Account                      │");
        System.out.println("│ 10.  List All Accounts                   │");
        System.out.println("│ 11.  Close Account                       │");
        System.out.println("│  0.  Exit                                │");
        System.out.println("└──────────────────────────────────────────┘");
    }

    // ══════════════════════════════════════════════════════════════════
    //  MENU OPERATIONS
    // ══════════════════════════════════════════════════════════════════

    // ── 1. Create Account ────────────────────────────────────────────
    private static void createAccount() {
        System.out.println("\n  ── Create New Savings Account ────────────");

        System.out.println("\n  Enter customer details:");
        String name    = readString("    Full Name : ");
        String email   = readString("    Email     : ");
        String phone   = readString("    Phone (10 digits) : ");
        String address = readString("    Address   : ");
        double deposit = readDouble("    Initial Deposit (min Rs.1,000) : ");

        Account account = bank.createSavingsAccount(
                name, email, phone, address, deposit);

        System.out.println("\n  ✓ Account created successfully!");
        System.out.println("  Account Number : " + account.getAccountNumber());
        System.out.println("  Account Type   : " + account.getAccountType());
        System.out.printf( "  Balance        : Rs.%,.2f%n", account.getBalance());
        System.out.println("  Rules          : " + account.getAccountRules());
    }

    // ── 2. Deposit ───────────────────────────────────────────────────
    private static void depositMoney()
            throws AccountNotFoundException, InvalidAmountException {
        System.out.println("\n  ── Deposit Money ─────────────────────────");
        String accNo  = readString("  Account Number : ");
        double amount = readDouble("  Amount to Deposit : ");
        bank.deposit(accNo, amount);
    }

    // ── 3. Withdraw ──────────────────────────────────────────────────
    private static void withdrawMoney()
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException {
        System.out.println("\n  ── Withdraw Money ────────────────────────");
        String accNo  = readString("  Account Number : ");
        double amount = readDouble("  Amount to Withdraw : ");
        bank.withdraw(accNo, amount);
    }

    // ── 4. Check Balance ─────────────────────────────────────────────
    private static void checkBalance() throws AccountNotFoundException {
        System.out.println("\n  ── Check Balance ─────────────────────────");
        String  accNo   = readString("  Account Number : ");
        Account account = bank.getAccount(accNo);
        System.out.printf("  Account  : %s (%s)%n",
                account.getAccountNumber(), account.getAccountType());
        System.out.printf("  Customer : %s%n", account.getCustomer().getName());
        System.out.printf("  Balance  : Rs.%,.2f%n", account.getBalance());
        System.out.printf("  Status   : %s%n", account.isActive() ? "ACTIVE" : "CLOSED");
    }

    // ── 5. Transfer ──────────────────────────────────────────────────
    private static void transferFunds()
            throws AccountNotFoundException, InsufficientFundsException,
                   InvalidAmountException {
        System.out.println("\n  ── Transfer Funds ────────────────────────");
        String fromAcc = readString("  From Account : ");
        String toAcc   = readString("  To Account   : ");
        double amount  = readDouble("  Amount       : ");
        bank.transfer(fromAcc, toAcc, amount);
    }

    // ── 6. Transaction History ───────────────────────────────────────
    private static void viewTransactionHistory()
            throws AccountNotFoundException {
        System.out.println("\n  ── Transaction History ───────────────────");
        String  accNo   = readString("  Account Number : ");
        Account account = bank.getAccount(accNo);

        List<Transaction> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("  No transactions found.");
            return;
        }

        System.out.printf("%n  Account: %s | Customer: %s | Type: %s%n",
                account.getAccountNumber(),
                account.getCustomer().getName(),
                account.getAccountType());

        String divider = "+" + "-".repeat(10) + "+" + "-".repeat(16) + "+"
                + "-".repeat(14) + "+" + "-".repeat(14) + "+"
                + "-".repeat(28) + "+" + "-".repeat(21) + "+";

        System.out.println(divider);
        System.out.printf("| %-8s | %-14s | %12s | %12s | %-26s | %-19s |%n",
                "TXN ID", "TYPE", "AMOUNT", "BALANCE", "DESCRIPTION", "DATE/TIME");
        System.out.println(divider);
        for (Transaction txn : history) {
            System.out.println(txn);
        }
        System.out.println(divider);
        System.out.printf("  Total transactions: %d%n", history.size());
    }

    // ── 7. Calculate Interest ────────────────────────────────────────
    private static void calculateInterest()
            throws AccountNotFoundException {
        System.out.println("\n  ── Calculate Interest ────────────────────");
        String accNo = readString("  Account Number : ");
        bank.calculateInterest(accNo);
    }

    // ── 8. Display Account Details ───────────────────────────────────
    private static void displayAccountDetails()
            throws AccountNotFoundException {
        System.out.println("\n  ── Account Details ───────────────────────");
        String  accNo   = readString("  Account Number : ");
        Account account = bank.getAccount(accNo);
        System.out.println();
        account.displayAccountDetails();
    }

    // ── 9. Search Account ────────────────────────────────────────────
    private static void searchAccount() {
        System.out.println("\n  ── Search Account ────────────────────────");
        String name = readString("  Customer Name (partial) : ");
        List<Account> results = bank.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("  No accounts found for: " + name);
            return;
        }

        printAccountTable(results);
        System.out.printf("  Found %d account(s).%n", results.size());
    }

    // ── 10. List All Accounts ────────────────────────────────────────
    private static void listAllAccounts() {
        System.out.println("\n  ── All Accounts ─────────────────────────");
        List<Account> all = bank.getAllAccounts();

        if (all.isEmpty()) {
            System.out.println("  No accounts in the system yet.");
            return;
        }

        printAccountTable(all);
        System.out.printf("  Total accounts: %d%n", all.size());
    }

    // ── 11. Close Account ────────────────────────────────────────────
    private static void closeAccount() throws AccountNotFoundException {
        System.out.println("\n  ── Close Account ────────────────────────");
        String accNo = readString("  Account Number : ");
        String confirm = readString("  Are you sure? (yes/no) : ");
        if (confirm.equalsIgnoreCase("yes")) {
            bank.closeAccount(accNo);
        } else {
            System.out.println("  Account closure cancelled.");
        }
    }

    // ══════════════════════════════════════════════════════════════════
    //  HELPER METHODS
    // ══════════════════════════════════════════════════════════════════

    private static void printAccountTable(List<Account> accounts) {
        String divider = "+" + "-".repeat(16) + "+" + "-".repeat(22) + "+"
                + "-".repeat(17) + "+" + "-".repeat(16) + "+"
                + "-".repeat(8) + "+";
        System.out.println(divider);
        System.out.printf("| %-14s | %-20s | %-15s | %-14s | %-6s |%n",
                "ACCOUNT NO", "CUSTOMER", "TYPE", "BALANCE", "STATUS");
        System.out.println(divider);
        for (Account acc : accounts) {
            System.out.println(acc);   // polymorphic toString()
        }
        System.out.println(divider);
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("  Please enter a valid number: ");
            sc.nextLine();
        }
        int value = sc.nextInt();
        sc.nextLine();   // consume trailing newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("  Please enter a valid amount: ");
            sc.nextLine();
        }
        double value = sc.nextDouble();
        sc.nextLine();   // consume trailing newline
        return value;
    }
}
