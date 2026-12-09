package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q1: Append an element to the end of a linked list
public class AppendToEnd {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + list);
        list.add("Yellow");      // add() always appends at the end
        System.out.println("After add(\"Yellow\"): " + list);
    }
}
