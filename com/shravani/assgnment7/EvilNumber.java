package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q17: Evil number - its binary form has an even number of 1s (9 = 1001 -> two 1s)
public class EvilNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        String binary = Integer.toBinaryString(n);
        int ones = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') ones++;
        }
        System.out.println("Binary of " + n + " is " + binary + " (" + ones + " ones)");
        if (ones % 2 == 0) {
            System.out.println(n + " is an Evil number");
        } else {
            System.out.println(n + " is not an Evil number");
        }
        sc.close();
    }
}
