package com.shravani.strings;

// Q47: Rearrange a string so the same characters are at least d positions apart
// Idea: place the most frequent characters first, each one d positions apart.
public class RearrangeDistanceApart {
    public static void main(String[] args) {
        String str = "accessories";
        int d = 4;
        int n = str.length();

        int[] count = new int[256];
        for (char c : str.toCharArray()) count[c]++;

        char[] result = new char[n];
        boolean possible = true;

        // repeat: pick the character with the highest remaining count
        for (int round = 0; round < n && possible; round++) {
            int best = -1;
            for (int c = 0; c < 256; c++) {
                if (count[c] > 0 && (best == -1 || count[c] > count[best])) best = c;
            }
            if (best == -1) break;

            int pos = 0;
            while (pos < n && result[pos] != 0) pos++;   // first empty position
            int times = count[best];
            for (int k = 0; k < times; k++) {
                if (pos + k * d >= n) {
                    possible = false;
                    break;
                }
                result[pos + k * d] = (char) best;
            }
            count[best] = 0;
        }

        System.out.println("The given string is: " + str + "  (d = " + d + ")");
        if (possible) {
            System.out.println("The string after arrange newly is:");
            System.out.println(new String(result));
        } else {
            System.out.println("It is not possible to rearrange the string");
        }
    }
}
