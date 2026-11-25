package com.shravani.assgnment4;

import java.util.Scanner;

// Q3: Sum of all digits of an integer between 0 and 1000
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an integer between 0 and 1000: ");
        int number = sc.nextInt();
        int temp = number;
        int sum = 0;
        while (temp > 0) {
            sum = sum + temp % 10;   // take the last digit
            temp = temp / 10;        // remove the last digit
        }
        System.out.println("The sum of all digits in " + number + " is " + sum);
        sc.close();
    }
}
