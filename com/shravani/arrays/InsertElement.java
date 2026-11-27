package com.shravani.arrays;

import java.util.Arrays;

// Q9: Insert an element at a specific position in an array
public class InsertElement {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int value = 99;
        int position = 2;   // index where the new value goes
        System.out.println("Original array: " + Arrays.toString(numbers));

        int[] result = new int[numbers.length + 1];
        for (int i = 0, j = 0; i < result.length; i++) {
            if (i == position) {
                result[i] = value;
            } else {
                result[i] = numbers[j];
                j++;
            }
        }
        System.out.println("After inserting " + value + " at index " + position + ": " + Arrays.toString(result));
    }
}
