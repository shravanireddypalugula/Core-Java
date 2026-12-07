package com.shravani.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Q15: Write a plain text file, then read it back
public class WriteAndReadFile {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        String path = "sample-files/shopping-list.txt";

        // Write (FileWriter replaces any existing content)
        FileWriter writer = new FileWriter(path);
        writer.write("Rice\n");
        writer.write("Milk\n");
        writer.write("Vegetables\n");
        writer.close();     // always close, or the text may not be saved
        System.out.println("Wrote 3 lines to " + path);

        // Read
        System.out.println("Reading it back:");
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("  " + line);
        }
        reader.close();
    }
}
