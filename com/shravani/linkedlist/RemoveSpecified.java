package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q12: Remove a specified element
public class RemoveSpecified {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + list);
        list.remove("Blue");          // remove by value
        System.out.println("After remove(\"Blue\"): " + list);
        list.remove(0);               // remove by index
        System.out.println("After remove(0): " + list);
    }
}
