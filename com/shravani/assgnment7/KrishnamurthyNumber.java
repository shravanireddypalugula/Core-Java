package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q19: Krishnamurthy number - sum of the factorials of its digits equals the number
// Example: 145 = 1! + 4! + 5! = 1 + 24 + 120
public class KrishnamurthyNumber {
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
            System.out.println(n + " is a Krishnamurthy number");
        } else {
            System.out.println(n + " is not a Krishnamurthy number");
        }
        sc.close();
    }
}
