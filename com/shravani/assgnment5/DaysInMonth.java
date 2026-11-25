package com.shravani.assgnment5;

import java.util.Scanner;

// Q7: Number of days in a month (using if / else)
public class DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a month number: ");
        int month = sc.nextInt();
        System.out.print("Input a year: ");
        int year = sc.nextInt();

        String[] monthNames = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        if (month < 1 || month > 12) {
            System.out.println("Invalid month number");
        } else {
            int days;
            if (month == 2) {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                if (leap) {
                    days = 29;
                } else {
                    days = 28;
                }
            } else if (month == 4 || month == 6 || month == 9 || month == 11) {
                days = 30;
            } else {
                days = 31;
            }
            System.out.println(monthNames[month - 1] + " " + year + " has " + days + " days");
        }
        sc.close();
    }
}
