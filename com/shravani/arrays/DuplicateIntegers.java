package com.shravani.arrays;

// Q12: Find duplicate values in an array of integers
public class DuplicateIntegers {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 5, 5, 6, 6, 7, 2, 2};
        System.out.print("Duplicate values: ");
        for (int i = 0; i < numbers.length; i++) {
            boolean seenBefore = false;
            for (int k = 0; k < i; k++) {
                if (numbers[k] == numbers[i]) seenBefore = true;
            }
            if (seenBefore) continue;   // already checked this value
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.print(numbers[i] + " ");
                    break;
                }
            }
        }
        System.out.println();
    }
}
