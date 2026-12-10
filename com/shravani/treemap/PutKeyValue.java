package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q1: Associate a value with a key in a TreeMap
public class PutKeyValue {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(20, "Green");
        // A TreeMap keeps its keys sorted, whatever order you add them in
        System.out.println("TreeMap: " + map);
    }
}
