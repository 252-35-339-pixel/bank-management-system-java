package bankmanagement;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("==============================================");
        System.out.println("          BANK MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            String choice = input.nextLine().trim();

            try {
                switch (choice) {
                    case "1": createAccount(); break;
                    case "2": depositMoney(); break;
                    case "3": withdrawMoney(); break;
                    case "4": checkBalance(); break;
                    case "5": showAllAccounts(); break;
                    case "6": showTransactions(); break;
                    case "0":
                        running = false;
                        System.out.println("Thank you for using Bank Management System.");
                        break;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        input.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ----------------");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Account Balance");
        System.out.println("5. Display All Accounts");
        System.out.println("6. View Transaction History");
        System.out.println("0. Exit");
        System.out.println("------------------------------------------");
    }

    private static void createAccount() {
        System.out.print("Enter account number: ");
        String number = input.nextLine().trim();
        System.out.print("Enter account holder name: ");
        String name = input.nextLine().trim();
        System.out.print("Enter initial deposit (BDT): ");
        double amount = Double.parseDouble(input.nextLine().trim());
        bank.createAccount(number, name, amount);
        System.out.println("Account created successfully.");
    }

    private static Account getAccountFromUser() {
        System.out.print("Enter account number: ");
        String number = input.nextLine().trim();
        Account account = bank.findAccount(number);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        return account;
    }

    private static void depositMoney() {
        Account account = getAccountFromUser();
        System.out.print("Enter deposit amount (BDT): ");
        account.deposit(Double.parseDouble(input.nextLine().trim()));
        System.out.println("Deposit successful. New balance: BDT " +
                String.format("%,.2f", account.getBalance()));
    }

    private static void withdrawMoney() {
        Account account = getAccountFromUser();
        System.out.print("Enter withdrawal amount (BDT): ");
        account.withdraw(Double.parseDouble(input.nextLine().trim()));
        System.out.println("Withdrawal successful. New balance: BDT " +
                String.format("%,.2f", account.getBalance()));
    }

    private static void checkBalance() {
        Account account = getAccountFromUser();
        System.out.println("Account Holder: " + account.getHolderName());
        System.out.println("Current Balance: BDT " + String.format("%,.2f", account.getBalance()));
    }

    private static void showAllAccounts() {
        List<Account> accounts = bank.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No account has been created yet.");
            return;
        }
        System.out.printf("%-14s %-24s %s%n", "Account No.", "Holder Name", "Balance");
        System.out.println("--------------------------------------------------------------");
        for (Account account : accounts) System.out.println(account);
    }

    private static void showTransactions() {
        Account account = getAccountFromUser();
        System.out.println("Transaction history for " + account.getHolderName() + ":");
        for (String transaction : account.getTransactions()) {
            System.out.println("- " + transaction);
        }
    }
}
