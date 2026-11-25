package com.shravani.assgnment4;

// Q13: Floor division and floor modulus
public class FloorDivMod {
    public static void main(String[] args) {
        int dividend = -17;
        int divisor = 5;
        System.out.println("Dividend: " + dividend + ", Divisor: " + divisor);
        System.out.println("Normal division (/): " + (dividend / divisor));
        System.out.println("Floor division: " + Math.floorDiv(dividend, divisor));
        System.out.println("Normal modulus (%): " + (dividend % divisor));
        System.out.println("Floor modulus: " + Math.floorMod(dividend, divisor));
    }
}
