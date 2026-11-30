package com.shravani.strings;

// Q40: Divide a string into n equal parts
public class DivideStringParts {
    public static void main(String[] args) {
        String str = "abcdefghijklmnopqrstuvwxy";
        int n = 5;
        System.out.println("The given string is: " + str);
        if (str.length() % n != 0) {
            System.out.println("The string can't be divided into " + n + " equal parts");
            return;
        }
        int partSize = str.length() / n;
        System.out.println("The string divided into " + n + " parts and they are:");
        for (int i = 0; i < str.length(); i = i + partSize) {
            System.out.println(str.substring(i, i + partSize));
        }
    }
}
