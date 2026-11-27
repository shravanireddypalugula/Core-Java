package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q4: Peterson number - sum of the factorials of its digits equals the number (145 = 1! + 4! + 5!)
public class PetersonNumber {
    static int factorial(int d) {
        int f = 1;
        for (int i = 2; i <= d; i++) f = f * i;
        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, sum = 0;
        while (temp > 0) {
            sum = sum + factorial(temp % 10);
            temp = temp / 10;
        }
        if (sum == n) {
            System.out.println(n + " is a Peterson number");
        } else {
            System.out.println(n + " is not a Peterson number");
        }
        sc.close();
    }
}
