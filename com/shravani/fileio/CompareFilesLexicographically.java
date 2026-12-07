package com.shravani.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Q6: Compare the contents of two files lexicographically (dictionary order)
public class CompareFilesLexicographically {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        FileWriter w1 = new FileWriter("sample-files/apple.txt");
        w1.write("apple pie recipe");
        w1.close();
        FileWriter w2 = new FileWriter("sample-files/banana.txt");
        w2.write("banana bread recipe");
        w2.close();

        String text1 = Files.readString(Path.of("sample-files/apple.txt"));
        String text2 = Files.readString(Path.of("sample-files/banana.txt"));

        // compareTo: negative = first comes before, 0 = same, positive = first comes after
        int result = text1.compareTo(text2);
        System.out.println("File 1: \"" + text1 + "\"");
        System.out.println("File 2: \"" + text2 + "\"");
        System.out.println("compareTo result: " + result);
        if (result < 0) {
            System.out.println("File 1 comes before File 2");
        } else if (result > 0) {
            System.out.println("File 1 comes after File 2");
        } else {
            System.out.println("Both files have the same content");
        }
    }
}
