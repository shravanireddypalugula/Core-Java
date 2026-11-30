package com.shravani.strings;

// Q34: Second most frequent character in a string
public class SecondMostFrequentChar {
    public static void main(String[] args) {
        String str = "successes";
        int[] count = new int[256];
        for (char c : str.toCharArray()) count[c]++;

        int first = 0, second = 0;           // highest and second-highest counts
        for (int n : count) {
            if (n > first) {
                second = first;
                first = n;
            } else if (n > second && n < first) {
                second = n;
            }
        }

        // print the first character (in string order) that has the second-highest count
        for (char c : str.toCharArray()) {
            if (count[c] == second) {
                System.out.println("The given string is: " + str);
                System.out.println("The second most frequent char in the string is: " + c);
                return;
            }
        }
        System.out.println("No second most frequent character");
    }
}
