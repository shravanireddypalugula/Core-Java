package com.shravani.arrays;

// Q4: Average value of array elements
public class ArrayAverage {
    public static void main(String[] args) {
        int[] numbers = {20, 30, 25, 35, 40};
        int sum = 0;
        for (int n : numbers) {
            sum = sum + n;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Average value: " + average);
    }
}
