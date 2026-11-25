package com.shravani.assgnment4;

// Q11: Test whether a double/float value is finite
public class FiniteCheck {
    public static void main(String[] args) {
        double d1 = 25.5;
        double d2 = 1.0 / 0;          // positive infinity
        float f1 = 12.3f;
        float f2 = 0.0f / 0;          // NaN (not a number)

        System.out.println(d1 + " is finite? " + Double.isFinite(d1));
        System.out.println(d2 + " is finite? " + Double.isFinite(d2));
        System.out.println(f1 + " is finite? " + Float.isFinite(f1));
        System.out.println(f2 + " is finite? " + Float.isFinite(f2));
    }
}
