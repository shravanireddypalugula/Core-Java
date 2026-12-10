package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q3: Add all elements of one priority queue to another
public class AddAllToAnother {
    public static void main(String[] args) {
        PriorityQueue<String> queue1 = new PriorityQueue<>(List.of("Red", "Green"));
        PriorityQueue<String> queue2 = new PriorityQueue<>(List.of("Blue", "Yellow"));
        queue2.addAll(queue1);
        System.out.println("queue2 after addAll(queue1): " + queue2);
        System.out.println("Head: " + queue2.peek());
    }
}
