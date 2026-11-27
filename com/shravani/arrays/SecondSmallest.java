package com.shravani.arrays;

// Q18: Second smallest element in an array
public class SecondSmallest {
    public static void main(String[] args) {
        int[] numbers = {10, 2, 789, 2, 45, 12};
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int n : numbers) {
            if (n < smallest) {
                second = smallest;
                smallest = n;
            } else if (n < second && n != smallest) {
                second = n;
            }
        }
        System.out.println("Smallest: " + smallest);
        System.out.println("Second smallest: " + second);
    }
}
