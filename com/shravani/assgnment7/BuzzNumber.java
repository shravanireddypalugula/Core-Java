package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q15: Buzz number - ends with 7 or is divisible by 7
public class BuzzNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n % 10 == 7 || n % 7 == 0) {
            System.out.println(n + " is a Buzz number");
        } else {
            System.out.println(n + " is not a Buzz number");
        }
        sc.close();
    }
}
