package com.shravani.assgnment4;

import java.util.Scanner;

// Q6: Compute Body Mass Index (BMI)
public class BodyMassIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input weight in pounds: ");
        double pounds = sc.nextDouble();
        System.out.print("Input height in inches: ");
        double inches = sc.nextDouble();

        double kilograms = pounds * 0.45359237;
        double meters = inches * 0.0254;
        double bmi = kilograms / (meters * meters);
        System.out.println("Body Mass Index is " + bmi);
        sc.close();
    }
}
