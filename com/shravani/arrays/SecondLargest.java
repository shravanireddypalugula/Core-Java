package com.shravani.arrays;

// Q17: Second largest element in an array
public class SecondLargest {
    public static void main(String[] args) {
        int[] numbers = {10, 789, 2, 789, 45, 12};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int n : numbers) {
            if (n > largest) {
                second = largest;
                largest = n;
            } else if (n > second && n != largest) {
                second = n;
            }
        }
        System.out.println("Largest: " + largest);
        System.out.println("Second largest: " + second);
    }
}
