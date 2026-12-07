package com.shravani.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q12: Read a plain text file, one character at a time with FileReader
public class ReadPlainTextFile {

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

        FileReader reader = new FileReader("sample-files/sample.txt");
        int ch;
        // read() returns the next character as a number, or -1 at the end of the file
        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }
        reader.close();
    }
}
