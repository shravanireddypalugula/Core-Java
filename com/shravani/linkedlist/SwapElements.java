package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q15: Swap two elements
public class SwapElements {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        Collections.swap(list, 0, 3);
        System.out.println("After swapping index 0 and 3: " + list);
    }
}
