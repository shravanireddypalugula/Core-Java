package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q7: Insert an element at the front
public class InsertAtFront {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + list);
        list.offerFirst("Pink");     // like addFirst, but returns true/false instead of throwing
        System.out.println("After offerFirst(\"Pink\"): " + list);
    }
}
