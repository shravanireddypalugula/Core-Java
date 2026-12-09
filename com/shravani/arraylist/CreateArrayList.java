package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q1: Create an ArrayList, add some colors and print the collection
public class CreateArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Orange");
        System.out.println("Colors: " + colors);
    }
}
