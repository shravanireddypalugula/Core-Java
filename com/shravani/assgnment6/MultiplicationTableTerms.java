package com.shravani.assgnment6;

import java.util.Scanner;

// Q14: Multiplication table of a given integer, up to n terms
public class MultiplicationTableTerms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the number (Table to be calculated): ");
        int number = sc.nextInt();
        System.out.print("Input number of terms: ");
        int terms = sc.nextInt();
        for (int i = 0; i <= terms; i++) {
            System.out.println(number + " X " + i + " = " + (number * i));
        }
        sc.close();
    }
}
