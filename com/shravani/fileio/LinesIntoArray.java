package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Q14: Store each line of a text file in an array
public class LinesIntoArray {

    // Creates sample-files/sample.txt (5 lines) so the program has a file to work with
    static void createSampleFile() throws IOException {
        new File("sample-files").mkdirs();
        FileWriter writer = new FileWriter("sample-files/sample.txt");
        writer.write("Java is a popular programming language.\n");
        writer.write("It is used to build web, mobile and desktop applications.\n");
        writer.write("Java programs run on the Java Virtual Machine.\n");
        writer.write("File handling lets programs save and load data.\n");
        writer.write("Practice makes a programmer confident.\n");
        writer.close();
    }

    public static void main(String[] args) throws IOException {
        createSampleFile();

        // We don't know how many lines there are, so collect them in an ArrayList first
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("sample-files/sample.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();

        String[] lines = list.toArray(new String[0]);   // ArrayList -> array
        System.out.println("Array has " + lines.length + " elements:");
        for (int i = 0; i < lines.length; i++) {
            System.out.println("lines[" + i + "] = " + lines[i]);
        }
    }
}
