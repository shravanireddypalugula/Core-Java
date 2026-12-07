package com.shravani.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Q10: Read the contents of a file into a byte array
public class ReadIntoByteArray {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        FileWriter writer = new FileWriter("sample-files/bytes.txt");
        writer.write("Hello Java");
        writer.close();

        byte[] data = Files.readAllBytes(Path.of("sample-files/bytes.txt"));
        System.out.println("Number of bytes: " + data.length);
        System.out.print("Bytes: ");
        for (byte b : data) {
            System.out.print(b + " ");
        }
        System.out.println();
        System.out.println("As text: " + new String(data));
    }
}
