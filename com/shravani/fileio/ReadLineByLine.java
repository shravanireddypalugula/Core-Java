package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q11: Read a file line by line with BufferedReader
public class ReadLineByLine {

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
        String line;
        int lineNumber = 1;
        // readLine() returns null when there are no more lines
        while ((line = reader.readLine()) != null) {
            System.out.println(lineNumber + ": " + line);
            lineNumber++;
        }
        reader.close();
    }
}
