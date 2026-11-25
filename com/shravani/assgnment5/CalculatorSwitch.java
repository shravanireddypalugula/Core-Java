package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q6: Simple calculator
public class CalculatorSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input first number: ");
        double a = sc.nextDouble();
        System.out.print("Input an operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Input second number: ");
        double b = sc.nextDouble();

        switch (op) {
            case '+':
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case '-':
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case '*':
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error. Cannot divide by zero");
                } else {
                    System.out.println(a + " / " + b + " = " + (a / b));
                }
                break;
            default:
                System.out.println("Invalid operator");
        }
        sc.close();
    }
}
