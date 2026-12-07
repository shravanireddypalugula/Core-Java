package com.shravani.exceptions;

// Q1: Throw an exception and catch it with try-catch
public class TryCatchDemo {

    public static void main(String[] args) {

        // Example 1: dividing by zero throws ArithmeticException
        try {
            int a = 10, b = 0;
            System.out.println("Trying to divide " + a + " by " + b);
            int result = a / b;                 // exception happens here
            System.out.println("Result: " + result);   // this line is skipped
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("finally block always runs\n");
        }

        // Example 2: a wrong array index throws ArrayIndexOutOfBoundsException
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Reading index 5 of an array of size 3");
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // Example 3: throwing an exception ourselves with the "throw" keyword
        try {
            int age = -5;
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative: " + age);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\nCaught IllegalArgumentException: " + e.getMessage());
        }

        System.out.println("\nThe program keeps running after handling the exceptions.");
    }
}
