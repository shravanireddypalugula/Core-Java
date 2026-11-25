package com.shravani.assgnment4;

import java.util.Scanner;

// Q4: Convert minutes into years and days
public class MinutesToYearsDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the number of minutes: ");
        long minutes = sc.nextLong();
        long minutesInYear = 60 * 24 * 365;
        long years = minutes / minutesInYear;
        long days = (minutes / 60 / 24) % 365;
        System.out.println(minutes + " minutes is approximately " + years + " years and " + days + " days");
        sc.close();
    }
}
