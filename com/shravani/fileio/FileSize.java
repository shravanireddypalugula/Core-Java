package com.shravani.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// Q9: Get the size of a file in bytes, KB and MB
public class FileSize {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        // Write about 250 KB of text so the numbers are meaningful
        FileWriter writer = new FileWriter("sample-files/big.txt");
        for (int i = 0; i < 5000; i++) {
            writer.write("This is line number " + i + " of a large sample file.\n");
        }
        writer.close();

        File file = new File("sample-files/big.txt");
        long bytes = file.length();
        double kb = bytes / 1024.0;
        double mb = kb / 1024.0;

        System.out.println("File: " + file.getPath());
        System.out.println("Size in bytes: " + bytes);
        System.out.printf("Size in KB: %.2f%n", kb);
        System.out.printf("Size in MB: %.4f%n", mb);
    }
}
