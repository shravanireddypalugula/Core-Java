package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q14: Remove all the elements
public class RemoveAll {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        list.clear();
        System.out.println("After clear(): " + list + " (size " + list.size() + ")");
    }
}
