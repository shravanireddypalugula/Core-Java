package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q9: Retrieve and remove the first element
public class PollFirst {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        System.out.println("poll(): " + queue.poll());
        System.out.println("After: " + queue + " (size " + queue.size() + ")");
    }
}
