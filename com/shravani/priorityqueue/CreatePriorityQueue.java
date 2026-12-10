package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q1: Create a priority queue, add colors and print it
public class CreatePriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.add("Red");
        queue.add("Green");
        queue.add("Blue");
        queue.add("Yellow");
        queue.add("White");
        // Printing shows the internal order: only the FIRST element is guaranteed to be the smallest
        System.out.println("PriorityQueue: " + queue);
        System.out.println("Head (smallest): " + queue.peek());
    }
}
