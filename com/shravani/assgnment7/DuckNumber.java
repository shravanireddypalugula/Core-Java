package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q16: Duck number - has a zero in it, but not at the start (3210, 1023 are duck numbers; 0123 is not)
public class DuckNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();   // read as text so a leading 0 is kept
        if (s.charAt(0) != '0' && s.indexOf('0') != -1) {
            System.out.println(s + " is a Duck number");
        } else {
            System.out.println(s + " is not a Duck number");
        }
        sc.close();
    }
}
