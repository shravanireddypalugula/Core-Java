package com.shravani.arrays;

import java.util.Arrays;

// Q7: Remove a specific element from an array (arrays have a fixed size, so we build a new one)
public class RemoveElement {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int remove = 30;
        System.out.println("Original array: " + Arrays.toString(numbers));

        int[] result = new int[numbers.length - 1];
        int j = 0;
        boolean removed = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == remove && !removed) {
                removed = true;   // skip this one element
                continue;
            }
            if (j < result.length) {
                result[j] = numbers[i];
                j++;
            }
        }
        if (removed) {
            System.out.println("After removing " + remove + ": " + Arrays.toString(result));
        } else {
            System.out.println(remove + " was not found in the array");
        }
    }
}
