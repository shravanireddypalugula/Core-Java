package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q5: Insert an element at a specified position
public class InsertAtPosition {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + list);
        list.add(1, "Pink");     // add(index, element)
        System.out.println("After add(1, \"Pink\"): " + list);
    }
}
