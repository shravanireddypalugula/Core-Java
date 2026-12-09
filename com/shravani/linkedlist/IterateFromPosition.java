package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q3: Iterate starting at a specified position
public class IterateFromPosition {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        int start = 2;
        System.out.println("Full list: " + list);
        System.out.println("Starting from index " + start + ":");
        Iterator<String> it = list.listIterator(start);   // listIterator(index) starts there
        while (it.hasNext()) {
            System.out.println("  " + it.next());
        }
    }
}
