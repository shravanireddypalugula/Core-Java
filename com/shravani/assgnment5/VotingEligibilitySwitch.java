package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q9: Check whether a person is eligible to vote (age 18 or older)
public class VotingEligibilitySwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your age: ");
        int age = sc.nextInt();

        // 1 means eligible, 0 means not eligible
        int eligible = (age >= 18) ? 1 : 0;

        switch (eligible) {
            case 1:
                System.out.println("You are eligible to vote");
                break;
            case 0:
                System.out.println("You are not eligible to vote");
                break;
        }
        sc.close();
    }
}
