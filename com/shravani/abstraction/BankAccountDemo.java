package com.shravani.abstraction;

// Q3: Abstract class BankAccount with deposit() and withdraw(); SavingsAccount and CurrentAccount
public class BankAccountDemo {

    static abstract class BankAccount {
        protected String accountNumber;
        protected double balance;

        BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        abstract void deposit(double amount);
        abstract void withdraw(double amount);

        // A normal (concrete) method shared by all account types
        void showBalance() {
            System.out.println(accountNumber + " balance: " + balance);
        }
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(String no, double balance) { super(no, balance); }

        void deposit(double amount) {
            balance = balance + amount;
            System.out.println("Savings: deposited " + amount);
        }

        void withdraw(double amount) {
            if (balance - amount >= 1000) {   // keep a minimum balance of 1000
                balance = balance - amount;
                System.out.println("Savings: withdrew " + amount);
            } else {
                System.out.println("Savings: denied - minimum balance of 1000 required");
            }
        }
    }

    static class CurrentAccount extends BankAccount {
        CurrentAccount(String no, double balance) { super(no, balance); }

        void deposit(double amount) {
            balance = balance + amount;
            System.out.println("Current: deposited " + amount);
        }

        void withdraw(double amount) {
            if (balance - amount >= -5000) {   // overdraft allowed up to 5000
                balance = balance - amount;
                System.out.println("Current: withdrew " + amount);
            } else {
                System.out.println("Current: denied - overdraft limit of 5000 exceeded");
            }
        }
    }

    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SAV-101", 5000);
        BankAccount current = new CurrentAccount("CUR-201", 2000);

        savings.deposit(1500);
        savings.withdraw(6000);
        savings.withdraw(2000);
        savings.showBalance();

        current.withdraw(6000);
        current.withdraw(2000);
        current.showBalance();
    }
}
