package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q2: Iterate through all elements
public class IteratePriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        System.out.println("Iterating (internal order, not sorted):");
        for (String c : queue) {
            System.out.println("  " + c);
        }
        System.out.println("Removing one by one with poll() gives sorted order:");
        while (!queue.isEmpty()) {
            System.out.println("  " + queue.poll());
        }
    }
}
