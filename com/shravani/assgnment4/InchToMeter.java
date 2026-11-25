package com.shravani.assgnment4;

import java.util.Scanner;

// Q2: Convert inches to meters (1 inch = 0.0254 meter)
public class InchToMeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a value for inch: ");
        double inch = sc.nextDouble();
        double meters = inch * 0.0254;
        System.out.println(inch + " inch is " + meters + " meters");
        sc.close();
    }
}
