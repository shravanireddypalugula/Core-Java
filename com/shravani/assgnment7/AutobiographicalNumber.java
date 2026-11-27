package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q12: Autobiographical number - the first digit says how many 0s it has,
// the second digit how many 1s, and so on (1210: one 0, two 1s, one 2, zero 3s)
public class AutobiographicalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();
        boolean result = s.length() <= 10;
        for (int i = 0; i < s.length() && result; i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) - '0' == i) count++;
            }
            if (count != s.charAt(i) - '0') result = false;
        }
        if (result) {
            System.out.println(s + " is an Autobiographical number");
        } else {
            System.out.println(s + " is not an Autobiographical number");
        }
        sc.close();
    }
}
