package com.shravani.assgnment6;

import java.util.Scanner;

// Q12: Input 5 numbers and find their sum and average
public class SumAverageFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the 5 numbers:");
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            int n = sc.nextInt();
            sum = sum + n;
        }
        double average = sum / 5.0;
        System.out.println("The sum of 5 no is : " + sum);
        System.out.println("The Average is : " + average);
        sc.close();
    }
}
