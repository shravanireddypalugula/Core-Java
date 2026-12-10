package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q4: Insert an element
public class InsertElement {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        queue.offer("Black");   // offer() = add()
        System.out.println("After offer(\"Black\"): " + queue);
        System.out.println("New head: " + queue.peek());
    }
}
