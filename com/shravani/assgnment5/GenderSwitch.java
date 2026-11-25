package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q2: Read gender (M/F) and print the gender
public class GenderSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input gender (M/F): ");
        char gender = sc.next().charAt(0);

        switch (gender) {
            case 'M':
            case 'm':
                System.out.println("Male");
                break;
            case 'F':
            case 'f':
                System.out.println("Female");
                break;
            default:
                System.out.println("Invalid input. Please enter M or F");
        }
        sc.close();
    }
}
