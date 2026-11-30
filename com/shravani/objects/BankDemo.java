package com.shravani.objects;

import java.util.ArrayList;

// Q7: Bank class with a collection of accounts, plus an Account class for each customer
public class BankDemo {

    static class Account {
        private String accountNumber;
        private String customerName;
        private double balance;

        Account(String accountNumber, String customerName, double balance) {
            this.accountNumber = accountNumber;
            this.customerName = customerName;
            this.balance = balance;
        }

        String getAccountNumber() { return accountNumber; }

        void deposit(double amount) {
            if (amount > 0) balance = balance + amount;
        }

        boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance = balance - amount;
                return true;
            }
            return false;
        }

        public String toString() {
            return accountNumber + " | " + customerName + " | Balance: " + balance;
        }
    }

    static class Bank {
        private ArrayList<Account> accounts = new ArrayList<>();

        void addAccount(Account a) {
            accounts.add(a);
            System.out.println("Account added: " + a);
        }

        void removeAccount(String accountNumber) {
            Account a = findAccount(accountNumber);
            if (a != null) {
                accounts.remove(a);
                System.out.println("Account removed: " + accountNumber);
            } else {
                System.out.println("Account not found: " + accountNumber);
            }
        }

        Account findAccount(String accountNumber) {
            for (Account a : accounts) {
                if (a.getAccountNumber().equals(accountNumber)) return a;
            }
            return null;
        }

        void deposit(String accountNumber, double amount) {
            Account a = findAccount(accountNumber);
            if (a != null) {
                a.deposit(amount);
                System.out.println("Deposited " + amount + " -> " + a);
            }
        }

        void withdraw(String accountNumber, double amount) {
            Account a = findAccount(accountNumber);
            if (a != null && a.withdraw(amount)) {
                System.out.println("Withdrew " + amount + " -> " + a);
            } else {
                System.out.println("Withdrawal of " + amount + " failed for " + accountNumber);
            }
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new Account("AC101", "Rama", 5000));
        bank.addAccount(new Account("AC102", "Sita", 3000));

        bank.deposit("AC101", 2000);
        bank.withdraw("AC102", 1000);
        bank.withdraw("AC102", 9000);
        bank.removeAccount("AC101");
        bank.removeAccount("AC999");
    }
}
