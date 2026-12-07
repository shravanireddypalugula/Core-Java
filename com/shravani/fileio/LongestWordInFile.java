package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q18: Find the longest word in a text file
public class LongestWordInFile {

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

        BufferedReader reader = new BufferedReader(new FileReader("sample-files/sample.txt"));
        String longest = "";
        String line;
        while ((line = reader.readLine()) != null) {
            String[] words = line.split("\\s+");
            for (String word : words) {
                String clean = word.replaceAll("[^a-zA-Z]", "");   // remove . , ! etc.
                if (clean.length() > longest.length()) {
                    longest = clean;
                }
            }
        }
        reader.close();

        System.out.println("Longest word: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
