package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q5: Test whether a hash set is empty
public class CheckEmpty {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        System.out.println("Empty? " + set.isEmpty());
        set.clear();
        System.out.println("After clear(), empty? " + set.isEmpty());
    }
}
