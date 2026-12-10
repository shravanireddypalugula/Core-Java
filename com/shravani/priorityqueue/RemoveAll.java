package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q5: Remove all elements
public class RemoveAll {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        queue.clear();
        System.out.println("After clear(): " + queue);
    }
}
