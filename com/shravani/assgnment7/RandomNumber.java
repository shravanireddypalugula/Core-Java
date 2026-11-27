package com.shravani.assgnment7;

import java.util.Random;

// Basic Q6: Generate random numbers in Java (two common ways)
public class RandomNumber {
    public static void main(String[] args) {
        // Way 1: Random class
        Random random = new Random();
        int number = random.nextInt(100) + 1;          // 1 to 100
        System.out.println("Random number (Random class, 1-100): " + number);

        // Way 2: Math.random() gives a decimal between 0.0 and 1.0
        int number2 = (int) (Math.random() * 100) + 1;  // 1 to 100
        System.out.println("Random number (Math.random, 1-100): " + number2);
    }
}
