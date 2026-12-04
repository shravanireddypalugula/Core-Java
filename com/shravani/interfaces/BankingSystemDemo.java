package com.shravani.interfaces;

import java.util.ArrayList;

// Q4: Banking system - Account interface; SavingsAccount and CurrentAccount implement it
//     and add their own methods; Bank keeps a list of accounts.
public class BankingSystemDemo {

    interface Account {
        void deposit(double amount);
        void withdraw(double amount);
        double calculateInterest();
        double viewBalance();
    }

    static class SavingsAccount implements Account {
        private String accountNumber;
        private double balance;
        private double interestRate = 4.0;   // percent per year

        SavingsAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) {
            balance = balance + amount;
            System.out.println(accountNumber + ": deposited " + amount);
        }

        public void withdraw(double amount) {
            if (balance - amount >= 500) {   // savings must keep a minimum of 500
                balance = balance - amount;
                System.out.println(accountNumber + ": withdrew " + amount);
            } else {
                System.out.println(accountNumber + ": withdrawal denied (minimum balance 500)");
            }
        }

        public double calculateInterest() { return balance * interestRate / 100; }
        public double viewBalance() { return balance; }

        // Unique to SavingsAccount
        void addMonthlyInterest() {
            double monthly = calculateInterest() / 12;
            balance = balance + monthly;
            System.out.printf("%s: monthly interest of %.2f added%n", accountNumber, monthly);
        }
    }

    static class CurrentAccount implements Account {
        private String accountNumber;
        private double balance;
        private double overdraftLimit = 2000;

        CurrentAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) {
            balance = balance + amount;
            System.out.println(accountNumber + ": deposited " + amount);
        }

        public void withdraw(double amount) {
            if (balance - amount >= -overdraftLimit) {   // can go negative up to the overdraft limit
                balance = balance - amount;
                System.out.println(accountNumber + ": withdrew " + amount);
            } else {
                System.out.println(accountNumber + ": withdrawal denied (overdraft limit " + overdraftLimit + ")");
            }
        }

        public double calculateInterest() { return 0; }   // current accounts earn no interest
        public double viewBalance() { return balance; }

        // Unique to CurrentAccount
        double getOverdraftLimit() { return overdraftLimit; }
    }

    static class Bank {
        private ArrayList<Account> accounts = new ArrayList<>();

        void addAccount(Account a) { accounts.add(a); }

        void showAllBalances() {
            System.out.println("--- All account balances ---");
            for (Account a : accounts) {
                System.out.printf("%s: balance %.2f, yearly interest %.2f%n",
                        a.getClass().getSimpleName(), a.viewBalance(), a.calculateInterest());
            }
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        SavingsAccount savings = new SavingsAccount("SAV-001", 10000);
        CurrentAccount current = new CurrentAccount("CUR-001", 3000);
        bank.addAccount(savings);
        bank.addAccount(current);

        savings.deposit(2000);
        savings.withdraw(11800);
        savings.addMonthlyInterest();

        current.withdraw(4500);
        current.withdraw(1000);
        System.out.println("CUR-001 overdraft limit: " + current.getOverdraftLimit());

        bank.showAllBalances();
    }
}
