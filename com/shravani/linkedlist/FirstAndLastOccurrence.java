package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q10: First and last occurrence of an element
public class FirstAndLastOccurrence {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Red", "Blue", "Red", "White"));
        System.out.println("List: " + list);
        System.out.println("First occurrence of Red: index " + list.indexOf("Red"));
        System.out.println("Last occurrence of Red: index " + list.lastIndexOf("Red"));
        System.out.println("First occurrence of Pink: index " + list.indexOf("Pink") + " (-1 = not found)");
    }
}
