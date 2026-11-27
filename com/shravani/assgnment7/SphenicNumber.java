package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q14: Sphenic number - product of exactly three different primes (30 = 2 * 3 * 5)
public class SphenicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, primeCount = 0;
        boolean repeated = false;
        for (int i = 2; i <= temp; i++) {
            if (temp % i == 0) {
                primeCount++;
                temp = temp / i;
                if (temp % i == 0) repeated = true;   // same prime twice, e.g. 12 = 2*2*3
                while (temp % i == 0) temp = temp / i;
            }
        }
        if (primeCount == 3 && !repeated) {
            System.out.println(n + " is a Sphenic number");
        } else {
            System.out.println(n + " is not a Sphenic number");
        }
        sc.close();
    }
}
