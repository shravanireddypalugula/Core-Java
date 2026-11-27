package com.shravani.assgnment7;


// Number Q35: Display odd numbers from 1 to 100
public class OddNumbers1To100 {
    public static void main(String[] args) {
        System.out.println("Odd numbers from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
