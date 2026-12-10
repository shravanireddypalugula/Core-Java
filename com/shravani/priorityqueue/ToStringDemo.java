package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q11: Convert priority queue elements to a string
public class ToStringDemo {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("PriorityQueue: " + queue);
        String text = queue.toString();
        System.out.println("As a string: " + text);
        System.out.println("String length: " + text.length());
    }
}
