package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q16: Append (add) text to the end of an existing file
public class AppendToFile {

    static void printFile(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("  " + line);
        }
        reader.close();
    }

    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        String path = "sample-files/diary.txt";

        FileWriter writer = new FileWriter(path);          // start fresh
        writer.write("Day 1: Learned Java basics\n");
        writer.close();
        System.out.println("Before appending:");
        printFile(path);

        FileWriter appender = new FileWriter(path, true);  // true = APPEND, keep existing text
        appender.write("Day 2: Learned exceptions\n");
        appender.write("Day 3: Learned file handling\n");
        appender.close();
        System.out.println("After appending:");
        printFile(path);
    }
}
