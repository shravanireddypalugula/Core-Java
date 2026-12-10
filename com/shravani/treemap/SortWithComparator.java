package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q7: Sort keys using a Comparator
public class SortWithComparator {
    public static void main(String[] args) {
        // Default: natural order (A-Z)
        TreeMap<String, Integer> natural = new TreeMap<>();
        natural.put("Mango", 3);
        natural.put("Apple", 5);
        natural.put("Banana", 2);
        natural.put("Kiwi", 8);
        System.out.println("Natural order (A-Z): " + natural);
        
        // Comparator: reverse order (Z-A)
        TreeMap<String, Integer> reverse = new TreeMap<>(Comparator.reverseOrder());
        reverse.putAll(natural);
        System.out.println("Reverse order (Z-A): " + reverse);
        
        // Custom comparator: shortest word first, then A-Z
        TreeMap<String, Integer> byLength = new TreeMap<>((a, b) -> {
            if (a.length() != b.length()) return a.length() - b.length();
            return a.compareTo(b);
        });
        byLength.putAll(natural);
        System.out.println("By word length: " + byLength);
    }
}
