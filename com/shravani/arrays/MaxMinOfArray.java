package com.shravani.arrays;

// Q10: Maximum and minimum value of an array
public class MaxMinOfArray {
    public static void main(String[] args) {
        int[] numbers = {25, 11, 7, 75, 56};
        int max = numbers[0];
        int min = numbers[0];
        for (int n : numbers) {
            if (n > max) max = n;
            if (n < min) min = n;
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}
