package com.shravani.arrays;

// Q5: Test if an array contains a specific value
public class ArrayContainsValue {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 56};
        int search = 23;
        boolean found = false;
        for (int n : numbers) {
            if (n == search) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("The array contains " + search);
        } else {
            System.out.println("The array does not contain " + search);
        }
    }
}
