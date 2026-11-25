package com.shravani.assgnment4;

import java.util.Scanner;

// Q7: Speed in m/s, km/h and miles/h (1 mile = 1609 meters)
public class SpeedCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input distance in meters: ");
        float distance = sc.nextFloat();
        System.out.print("Input hour: ");
        float hours = sc.nextFloat();
        System.out.print("Input minutes: ");
        float minutes = sc.nextFloat();
        System.out.print("Input seconds: ");
        float seconds = sc.nextFloat();

        float totalSeconds = hours * 3600 + minutes * 60 + seconds;
        float totalHours = totalSeconds / 3600;

        float metersPerSecond = distance / totalSeconds;
        float kmPerHour = (distance / 1000) / totalHours;
        float milesPerHour = (distance / 1609) / totalHours;

        System.out.println("Your speed in meters/second is " + metersPerSecond);
        System.out.println("Your speed in km/h is " + kmPerHour);
        System.out.println("Your speed in miles/h is " + milesPerHour);
        sc.close();
    }
}
