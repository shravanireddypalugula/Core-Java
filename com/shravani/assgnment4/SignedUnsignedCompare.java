package com.shravani.assgnment4;

// Q12: Compare two numbers as signed and as unsigned
// compare() returns a negative number, 0, or a positive number
public class SignedUnsignedCompare {
    public static void main(String[] args) {
        int a = -10;
        int b = 5;
        System.out.println("Signed compare of " + a + " and " + b + ": " + Integer.compare(a, b));
        System.out.println("Unsigned compare of " + a + " and " + b + ": " + Integer.compareUnsigned(a, b));
        System.out.println("(As unsigned, " + a + " is " + Integer.toUnsignedString(a) + ")");
    }
}
