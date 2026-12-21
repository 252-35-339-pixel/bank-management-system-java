package bankmanagement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> transactions;

    public Account(String accountNumber, String holderName, double initialDeposit) {
        if (accountNumber == null || accountNumber.trim().isEmpty())
            throw new IllegalArgumentException("Account number is required.");
        if (holderName == null || holderName.trim().isEmpty())
            throw new IllegalArgumentException("Account holder name is required.");
        if (initialDeposit < 0)
            throw new IllegalArgumentException("Initial deposit cannot be negative.");

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();
        transactions.add(String.format("Account opened with BDT %.2f", initialDeposit));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        balance += amount;
        transactions.add(String.format("Deposited BDT %.2f", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        if (amount > balance) throw new IllegalArgumentException("Insufficient balance.");
        balance -= amount;
        transactions.add(String.format("Withdrawn BDT %.2f", amount));
    }

    public List<String> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public String toString() {
        return String.format("%-14s %-24s BDT %,.2f", accountNumber, holderName, balance);
    }
}
