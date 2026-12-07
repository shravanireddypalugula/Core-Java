package com.shravani.exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q5: Read a file and throw an exception if the file is empty
public class EmptyFileCheck {

    static class EmptyFileException extends Exception {
        EmptyFileException(String message) {
            super(message);
        }
    }

    static void readFile(String path) throws FileNotFoundException, EmptyFileException {
        File file = new File(path);
        if (file.length() == 0) {          // length() = size in bytes
            throw new EmptyFileException(path + " is empty");
        }
        Scanner reader = new Scanner(file);
        System.out.println("Contents of " + path + ":");
        while (reader.hasNextLine()) {
            System.out.println("  " + reader.nextLine());
        }
        reader.close();
    }

    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        FileWriter w1 = new FileWriter("sample-files/notes.txt");
        w1.write("Buy milk\nFinish Java assignment");
        w1.close();
        FileWriter w2 = new FileWriter("sample-files/empty.txt");   // writes nothing
        w2.close();

        String[] files = {"sample-files/notes.txt", "sample-files/empty.txt"};
        for (String f : files) {
            try {
                readFile(f);
            } catch (EmptyFileException e) {
                System.out.println("Exception: " + e.getMessage());
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + f);
            }
        }
    }
}
