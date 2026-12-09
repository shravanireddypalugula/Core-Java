package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q19: Trim the capacity of an ArrayList to its current size
public class TrimCapacity {
    public static void main(String[] args) {
        // Capacity = how much room the list has reserved; size = how many elements it holds.
        ArrayList<String> colors = new ArrayList<>(100);   // room for 100, but empty
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        System.out.println("List: " + colors + ", size: " + colors.size() + " (capacity was 100)");
        colors.trimToSize();   // frees the unused room: capacity becomes 3
        System.out.println("After trimToSize(), capacity now matches the size: " + colors.size());
    }
}
