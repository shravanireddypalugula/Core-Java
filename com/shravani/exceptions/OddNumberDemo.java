package com.shravani.exceptions;

// Q2: A method that takes an integer and throws an exception if the number is odd.
//     Uses a custom (user-defined) exception class.
public class OddNumberDemo {

    // Custom exception: extend Exception and pass the message to the parent
    static class OddNumberException extends Exception {
        OddNumberException(String message) {
            super(message);
        }
    }

    // "throws" in the method header warns callers that this method can throw it
    static void checkEven(int number) throws OddNumberException {
        if (number % 2 != 0) {
            throw new OddNumberException(number + " is an odd number");
        }
        System.out.println(number + " is even - accepted");
    }

    public static void main(String[] args) {
        int[] tests = {4, 7, 10, 15};
        for (int n : tests) {
            try {
                checkEven(n);
            } catch (OddNumberException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}
