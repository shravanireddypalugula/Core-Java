package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q10: Convert a priority queue to an array
public class ToArray {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        Object[] array = queue.toArray();
        System.out.println("Array: " + Arrays.toString(array));
        System.out.println("Length: " + array.length);
    }
}
