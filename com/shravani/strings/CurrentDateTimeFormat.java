package com.shravani.strings;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Q15: Print the current date and time in a specific format
public class CurrentDateTimeFormat {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("h:mm a");
        System.out.println("Current Date and Time :");
        System.out.println(now.format(dateFormat));
        System.out.println(now.format(timeFormat).toLowerCase());
    }
}
