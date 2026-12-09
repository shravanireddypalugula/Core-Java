package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q26: Replace an element
public class ReplaceElement {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        String old = list.set(2, "Purple");
        System.out.println("Replaced " + old + " with Purple");
        System.out.println("After: " + list);
    }
}
