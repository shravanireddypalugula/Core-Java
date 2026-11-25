package com.shravani.assgnment4;

import java.math.BigInteger;

// Q14: Extract primitive type values from a BigInteger
public class BigIntegerToPrimitive {
    public static void main(String[] args) {
        BigInteger big = new BigInteger("123456789");

        byte b = big.byteValue();
        short s = big.shortValue();
        int i = big.intValue();
        long l = big.longValue();
        float f = big.floatValue();
        double d = big.doubleValue();

        System.out.println("BigInteger value: " + big);
        System.out.println("byte value: " + b);
        System.out.println("short value: " + s);
        System.out.println("int value: " + i);
        System.out.println("long value: " + l);
        System.out.println("float value: " + f);
        System.out.println("double value: " + d);
    }
}
