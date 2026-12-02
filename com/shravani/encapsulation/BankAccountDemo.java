package com.shravani.encapsulation;

// Q2: BankAccount with private accountNumber and balance, plus public getters and setters
public class BankAccountDemo {

    static class BankAccount {
        private String accountNumber;
        private double balance;

        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

        public double getBalance() { return balance; }
        public void setBalance(double balance) {
            if (balance >= 0) {
                this.balance = balance;
            } else {
                System.out.println("Balance cannot be negative");
            }
        }
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setAccountNumber("SB1234567890");
        acc.setBalance(5000);
        System.out.println("Account: " + acc.getAccountNumber() + ", Balance: " + acc.getBalance());

        acc.setBalance(-200);          // rejected
        acc.setBalance(7500);
        System.out.println("Account: " + acc.getAccountNumber() + ", Balance: " + acc.getBalance());
    }
}
