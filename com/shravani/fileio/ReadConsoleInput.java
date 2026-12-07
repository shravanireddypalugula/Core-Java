package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Q8: Read input from the console using BufferedReader
// (another way besides Scanner - BufferedReader reads whole lines as text)
public class ReadConsoleInput {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = reader.readLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(reader.readLine().trim());   // text -> number

        System.out.println("Hello " + name + ", next year you will be " + (age + 1));
    }
}
