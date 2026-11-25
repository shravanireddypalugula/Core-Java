package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q7: Print a remark according to the grade
public class GradeRemarkSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your grade (A, B, C, D, F): ");
        char grade = Character.toUpperCase(sc.next().charAt(0));

        switch (grade) {
            case 'A':
                System.out.println("Excellent!");
                break;
            case 'B':
                System.out.println("Very Good");
                break;
            case 'C':
                System.out.println("Good");
                break;
            case 'D':
                System.out.println("Passed, but needs improvement");
                break;
            case 'F':
                System.out.println("Failed. Better try again");
                break;
            default:
                System.out.println("Invalid grade");
        }
        sc.close();
    }
}
