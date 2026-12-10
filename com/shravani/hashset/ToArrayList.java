package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q9: Convert a hash set to a List/ArrayList
public class ToArrayList {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        List<String> list = new ArrayList<>(set);
        System.out.println("ArrayList: " + list);
        System.out.println("First element of the list: " + list.get(0));
    }
}
