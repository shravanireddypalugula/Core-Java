package com.shravani.arrays;

// Q14: Common elements between two string arrays
public class CommonStrings {
    public static void main(String[] args) {
        String[] first = {"Python", "Java", "C", "Go"};
        String[] second = {"Ruby", "Java", "Go", "Swift"};
        System.out.print("Common elements: ");
        for (String a : first) {
            for (String b : second) {
                if (a.equals(b)) {
                    System.out.print(a + " ");
                    break;
                }
            }
        }
        System.out.println();
    }
}
