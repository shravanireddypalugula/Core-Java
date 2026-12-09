package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q2: Iterate through all elements of a linked list
public class IterateLinkedList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("For-each loop:");
        for (String c : list) {
            System.out.println("  " + c);
        }
        System.out.println("Iterator:");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println("  " + it.next());
        }
    }
}
