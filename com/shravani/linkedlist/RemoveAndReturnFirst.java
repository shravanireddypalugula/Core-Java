package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q19: Remove and return the first element
public class RemoveAndReturnFirst {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        String first = list.poll();     // removes AND returns the first element (null if empty)
        System.out.println("poll() returned: " + first);
        System.out.println("After: " + list);
    }
}
