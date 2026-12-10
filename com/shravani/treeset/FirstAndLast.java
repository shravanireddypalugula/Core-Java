package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q5: First and last elements
public class FirstAndLast {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("TreeSet (sorted): " + set);
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
    }
}
