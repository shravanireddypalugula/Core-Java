package com.shravani.arrays;

import java.util.Arrays;

// Q11: Reverse an array of integers
public class ReverseArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6};
        System.out.println("Original array: " + Arrays.toString(numbers));
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
