package com.shravani.assgnment6;

import java.util.Scanner;

// Q17: Right angle triangle where the number repeats in a row (1, 22, 333, ...)
public class RepeatNumberTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of rows: ");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
        sc.close();
    }
}
