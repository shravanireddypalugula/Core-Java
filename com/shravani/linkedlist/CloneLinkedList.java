package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q18: Clone a linked list to another linked list
public class CloneLinkedList {
    public static void main(String[] args) {
        LinkedList<String> original = new LinkedList<>(List.of("Red", "Green", "Blue"));
        @SuppressWarnings("unchecked")
        LinkedList<String> copy = (LinkedList<String>) original.clone();
        copy.add("White");     // changing the clone leaves the original alone
        System.out.println("Original: " + original);
        System.out.println("Clone (after adding White): " + copy);
    }
}
