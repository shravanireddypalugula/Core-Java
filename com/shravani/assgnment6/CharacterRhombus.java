package com.shravani.assgnment6;

import java.util.Scanner;

// Q26: Character rhombus (A, ABA, ABCBA, ...)
public class CharacterRhombus {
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
        for (int j = 0; j < i; j++) {          // going up: A B C
            System.out.print((char) ('A' + j));
        }
        for (int j = i - 2; j >= 0; j--) {     // going down: B A
            System.out.print((char) ('A' + j));
        }
        System.out.println();
    }
}
