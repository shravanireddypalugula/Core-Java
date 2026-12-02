package com.shravani.polymorphism;

// Q9: BankAccount with deposit() and withdraw(); SavingsAccount and CheckingAccount
//     override withdraw() with different limits and fees
public class BankAccountWithdrawDemo {

    static class BankAccount {
        protected String type;
        protected double balance;

        BankAccount(String type, double balance) {
            this.type = type;
            this.balance = balance;
        }

        void deposit(double amount) {
            balance = balance + amount;
            System.out.println(type + ": deposited " + amount + ". Balance: " + balance);
        }

        void withdraw(double amount) {
            if (amount <= balance) {
                balance = balance - amount;
                System.out.println(type + ": withdrew " + amount + ". Balance: " + balance);
            } else {
                System.out.println(type + ": insufficient funds");
            }
        }
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(double balance) { super("Savings", balance); }

        @Override
        void withdraw(double amount) {
            double limit = 1000;   // max per withdrawal, no fee
            if (amount > limit) {
                System.out.println("Savings: limit is " + limit + " per withdrawal. Denied.");
            } else {
                super.withdraw(amount);
            }
        }
    }

    static class CheckingAccount extends BankAccount {
        CheckingAccount(double balance) { super("Checking", balance); }

        @Override
        void withdraw(double amount) {
            double limit = 5000;
            double fee = 2;        // flat fee per withdrawal
            if (amount > limit) {
                System.out.println("Checking: limit is " + limit + " per withdrawal. Denied.");
            } else if (amount + fee > balance) {
                System.out.println("Checking: insufficient funds (amount + fee " + fee + ")");
            } else {
                balance = balance - amount - fee;
                System.out.println("Checking: withdrew " + amount + " + fee " + fee + ". Balance: " + balance);
            }
        }
    }

    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(3000);
        BankAccount checking = new CheckingAccount(8000);

        savings.deposit(500);
        savings.withdraw(800);
        savings.withdraw(1500);

        checking.deposit(1000);
        checking.withdraw(2000);
        checking.withdraw(6000);
    }
}
