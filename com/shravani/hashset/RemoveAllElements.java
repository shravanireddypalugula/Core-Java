package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q12: Remove all elements from a hash set
public class RemoveAllElements {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        set.removeAll(new HashSet<>(set));   // removeAll with a copy of itself
        System.out.println("After removeAll: " + set);
        // set.clear() does the same thing more simply
    }
}
