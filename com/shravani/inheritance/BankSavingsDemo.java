package com.shravani.inheritance;

// Q5: BankAccount with deposit() and withdraw(); SavingsAccount stops withdrawals that drop the balance below 100
public class BankSavingsDemo {

    static class BankAccount {
        protected double balance;

        BankAccount(double balance) {
            this.balance = balance;
        }

        void deposit(double amount) {
            balance = balance + amount;
            System.out.println("Deposited " + amount + ". Balance: " + balance);
        }

        void withdraw(double amount) {
            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrew " + amount + ". Balance: " + balance);
            } else {
                System.out.println("Insufficient funds");
            }
        }
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(double balance) {
            super(balance);
        }

        @Override
        void withdraw(double amount) {
            if (balance - amount < 100) {
                System.out.println("Withdrawal of " + amount + " denied. Minimum balance of 100 must be kept.");
            } else {
                super.withdraw(amount);   // reuse the parent's withdraw logic
            }
        }
    }

    public static void main(String[] args) {
        SavingsAccount acc = new SavingsAccount(500);
        acc.deposit(200);
        acc.withdraw(300);
        acc.withdraw(350);
    }
}
