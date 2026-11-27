package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q11: Simple ATM program with a menu
public class AtmProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;
        int pin = 1234;

        System.out.print("Enter your PIN: ");
        if (sc.nextInt() != pin) {
            System.out.println("Wrong PIN. Card blocked for today.");
            sc.close();
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance is: " + balance);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw <= 0) {
                        System.out.println("Invalid amount");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance");
                    } else {
                        balance = balance - withdraw;
                        System.out.println("Please collect your cash. New balance: " + balance);
                    }
                    break;
                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    if (deposit <= 0) {
                        System.out.println("Invalid amount");
                    } else {
                        balance = balance + deposit;
                        System.out.println("Deposited. New balance: " + balance);
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
        sc.close();
    }
}
