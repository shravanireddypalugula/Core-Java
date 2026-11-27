package com.shravani.assgnment6;

import java.util.Scanner;

// Q13: Display the cube of numbers up to a given integer
public class CubeOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of terms: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("Number is : " + i + " and cube of " + i + " is : " + (i * i * i));
        }
        sc.close();
    }
}
