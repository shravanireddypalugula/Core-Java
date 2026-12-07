package com.shravani.exceptions;

import java.util.Scanner;

// Q6: Read a list of integers from the user and throw an exception if any number is a duplicate
public class DuplicateNumberCheck {

    static class DuplicateNumberException extends Exception {
        DuplicateNumberException(String message) {
            super(message);
        }
    }

    static void checkDuplicates(int[] numbers) throws DuplicateNumberException {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    throw new DuplicateNumberException("Duplicate number found: " + numbers[i]);
                }
            }
        }
        System.out.println("No duplicates - all numbers are unique");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int count = sc.nextInt();
        int[] numbers = new int[count];
        System.out.println("Enter " + count + " numbers:");
        for (int i = 0; i < count; i++) {
            numbers[i] = sc.nextInt();
        }
        sc.close();

        try {
            checkDuplicates(numbers);
        } catch (DuplicateNumberException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
