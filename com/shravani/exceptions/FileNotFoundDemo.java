package com.shravani.exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q3: A method that reads a file and throws an exception if the file is not found
public class FileNotFoundDemo {

    static void readFile(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner reader = new Scanner(file);   // throws FileNotFoundException if the file is missing
        System.out.println("Contents of " + path + ":");
        while (reader.hasNextLine()) {
            System.out.println("  " + reader.nextLine());
        }
        reader.close();
    }

    public static void main(String[] args) throws IOException {
        // Create a sample file so there is one file that exists
        new File("sample-files").mkdirs();
        FileWriter writer = new FileWriter("sample-files/hello.txt");
        writer.write("Hello from a file!\nThis file exists.");
        writer.close();

        String[] paths = {"sample-files/hello.txt", "sample-files/missing.txt"};
        for (String path : paths) {
            try {
                readFile(path);
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + path);
            }
        }
    }
}
