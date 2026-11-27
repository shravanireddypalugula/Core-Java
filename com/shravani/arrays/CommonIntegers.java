package com.shravani.arrays;

// Q15: Common elements between two integer arrays
public class CommonIntegers {
    public static void main(String[] args) {
        int[] first = {1, 2, 5, 5, 8, 9};
        int[] second = {2, 5, 7, 9, 10};
        System.out.print("Common elements: ");
        for (int i = 0; i < first.length; i++) {
            boolean seenBefore = false;
            for (int k = 0; k < i; k++) {
                if (first[k] == first[i]) seenBefore = true;
            }
            if (seenBefore) continue;   // don't print the same value twice
            for (int b : second) {
                if (first[i] == b) {
                    System.out.print(first[i] + " ");
                    break;
                }
            }
        }
        System.out.println();
    }
}
