package com.shravani.assgnment4;

// Q15: Next floating-point value toward positive and negative infinity
public class NextAfterInfinity {
    public static void main(String[] args) {
        double d = 1.2;
        float f = 1.2f;

        System.out.println("Double: " + d);
        System.out.println("Next toward +infinity: " + Math.nextAfter(d, Double.POSITIVE_INFINITY));
        System.out.println("Next toward -infinity: " + Math.nextAfter(d, Double.NEGATIVE_INFINITY));

        System.out.println("Float: " + f);
        System.out.println("Next toward +infinity: " + Math.nextAfter(f, Double.POSITIVE_INFINITY));
        System.out.println("Next toward -infinity: " + Math.nextAfter(f, Double.NEGATIVE_INFINITY));
    }
}
