package com.shravani.arrays;

// Q13: Find duplicate values in an array of strings
public class DuplicateStrings {
    public static void main(String[] args) {
        String[] names = {"Rama", "Krishna", "Sita", "Rama", "Arjun", "Sita"};
        System.out.print("Duplicate values: ");
        for (int i = 0; i < names.length; i++) {
            boolean seenBefore = false;
            for (int k = 0; k < i; k++) {
                if (names[k].equals(names[i])) seenBefore = true;
            }
            if (seenBefore) continue;
            for (int j = i + 1; j < names.length; j++) {
                if (names[i].equals(names[j])) {
                    System.out.print(names[i] + " ");
                    break;
                }
            }
        }
        System.out.println();
    }
}
