package com.shravani.assgnment3;

// Q14: Print an American flag
public class AmericanFlag {
    public static void main(String[] args) {
        String starsLong = "* * * * * * ==================================";
        String starsShort = " * * * * *  ==================================";
        String stripe = "==============================================";

        for (int i = 0; i < 9; i++) {
            if (i % 2 == 0) {
                System.out.println(starsLong);
            } else {
                System.out.println(starsShort);
            }
        }
        for (int i = 0; i < 6; i++) {
            System.out.println(stripe);
        }
    }
}
