package com.shravani.arrays;

// Q2: Sum of the values of an array
public class SumOfArray {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int n : numbers) {
            sum = sum + n;
        }
        System.out.println("Sum of array values: " + sum);
    }
}
