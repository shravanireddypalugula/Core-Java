package com.shravani.assgnment4;

import java.util.Scanner;

// Q5: Print the current time, using an offset (in hours) from GMT
public class CurrentTimeGMT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the time zone offset to GMT: ");
        long offset = sc.nextLong();

        long totalMillis = System.currentTimeMillis();
        long totalSeconds = totalMillis / 1000;
        long currentSecond = totalSeconds % 60;
        long totalMinutes = totalSeconds / 60;
        long currentMinute = totalMinutes % 60;
        long totalHours = totalMinutes / 60;
        long currentHour = ((totalHours + offset) % 24 + 24) % 24;

        System.out.printf("Current time is %02d:%02d:%02d%n", currentHour, currentMinute, currentSecond);
        sc.close();
    }
}
