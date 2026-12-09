package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q20: Retrieve, but do not remove, the first element
public class PeekFirst {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("List: " + list);
        System.out.println("peekFirst(): " + list.peekFirst());   // looks only - nothing is removed
        System.out.println("List is unchanged: " + list);
    }
}
