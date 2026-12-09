package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q8: Insert an element at the end
public class InsertAtEnd {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + list);
        list.offerLast("Purple");    // like addLast
        System.out.println("After offerLast(\"Purple\"): " + list);
    }
}
