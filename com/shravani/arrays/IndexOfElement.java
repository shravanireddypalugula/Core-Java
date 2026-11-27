package com.shravani.arrays;

// Q6: Find the index of an array element
public class IndexOfElement {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 56};
        int search = 7;
        int index = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            System.out.println("Index of " + search + " is " + index);
        } else {
            System.out.println(search + " is not in the array");
        }
    }
}
