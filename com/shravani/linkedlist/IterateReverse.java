package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q4: Iterate a linked list in reverse order
public class IterateReverse {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Original: " + list);
        System.out.println("Reverse order:");
        Iterator<String> it = list.descendingIterator();   // walks from the last element to the first
        while (it.hasNext()) {
            System.out.println("  " + it.next());
        }
    }
}
