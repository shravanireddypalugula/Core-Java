package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q7: Convert a hash set to an array
public class ToArray {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        String[] array = set.toArray(new String[0]);
        System.out.println("Array: " + Arrays.toString(array));
        System.out.println("Array length: " + array.length);
    }
}
