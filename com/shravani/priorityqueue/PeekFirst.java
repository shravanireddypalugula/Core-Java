package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q8: Retrieve the first element
public class PeekFirst {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        System.out.println("peek(): " + queue.peek() + " (looks only, nothing removed)");
        System.out.println("Size is still: " + queue.size());
    }
}
