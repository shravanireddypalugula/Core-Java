package com.shravani.arrays;

import java.util.Arrays;

// Q8: Copy an array by iterating over it
public class CopyArray {
    public static void main(String[] args) {
        int[] original = {5, 10, 15, 20, 25};
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        System.out.println("Original array: " + Arrays.toString(original));
        System.out.println("Copied array: " + Arrays.toString(copy));
    }
}
