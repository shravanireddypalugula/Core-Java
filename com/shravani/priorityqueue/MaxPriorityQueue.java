package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q12: Change a priority queue to a maximum priority queue
public class MaxPriorityQueue {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(15, 3, 42, 8, 27);
        
        PriorityQueue<Integer> minQueue = new PriorityQueue<>(numbers);                         // default: smallest first
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>(Collections.reverseOrder());      // biggest first
        maxQueue.addAll(numbers);
        
        System.out.print("Min priority queue (poll order): ");
        while (!minQueue.isEmpty()) System.out.print(minQueue.poll() + " ");
        System.out.println();
        System.out.print("Max priority queue (poll order): ");
        while (!maxQueue.isEmpty()) System.out.print(maxQueue.poll() + " ");
        System.out.println();
    }
}
