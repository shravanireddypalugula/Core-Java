package com.shravani.assgnment3;

import java.util.Scanner;

// Q12: Average of three numbers
public class AverageOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input first number: ");
        double a = sc.nextDouble();
        System.out.print("Input second number: ");
        double b = sc.nextDouble();
        System.out.print("Input third number: ");
        double c = sc.nextDouble();
        double average = (a + b + c) / 3;
        System.out.println("Average of three numbers: " + average);
        sc.close();
    }
}
