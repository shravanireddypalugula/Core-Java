package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q13: Remove the first and last elements
public class RemoveFirstAndLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        String first = list.removeFirst();
        String last = list.removeLast();
        System.out.println("Removed first: " + first + ", removed last: " + last);
        System.out.println("After: " + list);
    }
}
