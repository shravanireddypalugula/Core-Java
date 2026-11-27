package com.shravani.assgnment6;

import java.util.Scanner;

// Q25: Number rhombus (1, 212, 32123, ...)
public class NumberRhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            printRow(i, n);
        }
        for (int i = n - 1; i >= 1; i--) {
            printRow(i, n);
        }
        sc.close();
    }

    static void printRow(int i, int n) {
        for (int s = 1; s <= n - i; s++) {
            System.out.print(" ");
        }
        for (int j = i; j >= 1; j--) {      // counting down: 3 2 1
            System.out.print(j);
        }
        for (int j = 2; j <= i; j++) {      // counting up: 2 3
            System.out.print(j);
        }
        System.out.println();
    }
}
