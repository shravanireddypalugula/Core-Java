package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q10: Maximum of two numbers
public class MaxOfTwoSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input first number: ");
        int a = sc.nextInt();
        System.out.print("Input second number: ");
        int b = sc.nextInt();

        // 1 if a is bigger, 0 if b is bigger or they are equal
        int aIsBigger = (a > b) ? 1 : 0;

        switch (aIsBigger) {
            case 1:
                System.out.println("Maximum is " + a);
                break;
            case 0:
                System.out.println("Maximum is " + b);
                break;
        }
        sc.close();
    }
}
