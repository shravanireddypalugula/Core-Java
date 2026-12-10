package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q12: Get a collection view of the values
public class ValuesView {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        Collection<String> values = map.values();
        System.out.println("Values: " + values);
    }
}
