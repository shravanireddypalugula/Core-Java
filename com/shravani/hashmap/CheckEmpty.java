package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q5: Check whether a map is empty
public class CheckEmpty {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        System.out.println(map + " is empty? " + map.isEmpty());
        map.clear();
        System.out.println(map + " is empty? " + map.isEmpty());
    }
}
