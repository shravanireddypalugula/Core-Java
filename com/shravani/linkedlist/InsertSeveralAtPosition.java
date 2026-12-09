package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q9: Insert several elements at a specified position
public class InsertSeveralAtPosition {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        List<String> extra = List.of("Pink", "Orange", "Grey");
        System.out.println("Before: " + list);
        list.addAll(1, extra);   // insert the whole collection starting at index 1
        System.out.println("After addAll(1, " + extra + "): " + list);
    }
}
