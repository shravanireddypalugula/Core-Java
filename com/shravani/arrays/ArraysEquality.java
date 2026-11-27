package com.shravani.arrays;

import java.util.Arrays;

// Q20: Test whether two arrays are equal (same length and same values in the same order)
public class ArraysEquality {
    static boolean areEqual(int[] x, int[] y) {
        if (x.length != y.length) return false;
        for (int i = 0; i < x.length; i++) {
            if (x[i] != y[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6, 8};
        int[] b = {2, 4, 6, 8};
        int[] c = {2, 4, 8, 6};

        System.out.println("a and b equal (loop)? " + areEqual(a, b));
        System.out.println("a and c equal (loop)? " + areEqual(a, c));
        System.out.println("a and b equal (Arrays.equals)? " + Arrays.equals(a, b));
    }
}
