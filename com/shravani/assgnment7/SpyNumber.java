package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q10: Spy number - sum of digits equals product of digits (1124 -> 1+1+2+4 = 8, 1*1*2*4 = 8)
public class SpyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, sum = 0, product = 1;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            product = product * digit;
            temp = temp / 10;
        }
        if (sum == product) {
            System.out.println(n + " is a Spy number");
        } else {
            System.out.println(n + " is not a Spy number");
        }
        sc.close();
    }
}
