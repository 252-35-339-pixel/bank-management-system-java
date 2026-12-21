package bankmanagement;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final List<Account> accounts = new ArrayList<>();

    public void createAccount(String accountNumber, String holderName, double initialDeposit) {
        if (findAccount(accountNumber) != null)
            throw new IllegalArgumentException("This account number already exists.");
        accounts.add(new Account(accountNumber, holderName, initialDeposit));
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) return account;
        }
        return null;
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}
