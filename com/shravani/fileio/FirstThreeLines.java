package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q17: Read only the first 3 lines of a file
public class FirstThreeLines {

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
        System.out.println("First 3 lines:");
        for (int i = 1; i <= 3; i++) {
            String line = reader.readLine();
            if (line == null) break;      // the file has fewer than 3 lines
            System.out.println(i + ": " + line);
        }
        reader.close();
    }
}
