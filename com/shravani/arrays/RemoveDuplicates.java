package com.shravani.arrays;

import java.util.Arrays;

// Q16: Remove duplicate elements from an array
public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 4, 4, 4, 5, 1};
        System.out.println("Original array: " + Arrays.toString(numbers));

        int[] temp = new int[numbers.length];
        int count = 0;
        for (int n : numbers) {
            boolean exists = false;
            for (int i = 0; i < count; i++) {
                if (temp[i] == n) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                temp[count] = n;
                count++;
            }
        }
        int[] result = Arrays.copyOf(temp, count);
        System.out.println("Without duplicates: " + Arrays.toString(result));
    }
}
