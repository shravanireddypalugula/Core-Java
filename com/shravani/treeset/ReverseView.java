package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q4: Reverse-order view of a tree set
public class ReverseView {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("TreeSet (sorted): " + set);
        System.out.println("Reverse (descendingSet): " + set.descendingSet());
    }
}
