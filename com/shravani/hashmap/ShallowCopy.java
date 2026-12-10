package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q6: Get a shallow copy of a HashMap
public class ShallowCopy {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        @SuppressWarnings("unchecked")
        HashMap<Integer, String> copy = (HashMap<Integer, String>) map.clone();
        System.out.println("Original: " + map);
        System.out.println("Clone:    " + copy);
        copy.put(5, "White");     // adding to the copy does not change the original
        System.out.println("After adding 5=White to the clone:");
        System.out.println("Original: " + map);
        System.out.println("Clone:    " + copy);
        // "Shallow" = the keys and values themselves are shared, not duplicated.
    }
}
