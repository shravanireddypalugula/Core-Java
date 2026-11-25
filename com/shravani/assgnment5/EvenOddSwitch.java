package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q4: Check whether a number is even or odd
public class EvenOddSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        int n = sc.nextInt();

        switch (Math.abs(n % 2)) {
            case 0:
                System.out.println(n + " is Even");
                break;
            case 1:
                System.out.println(n + " is Odd");
                break;
        }
        sc.close();
    }
}
