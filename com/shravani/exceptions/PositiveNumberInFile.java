package com.shravani.exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Q4: Read a list of numbers from a file and throw an exception if any number is positive
public class PositiveNumberInFile {

    static class PositiveNumberException extends Exception {
        PositiveNumberException(String message) {
            super(message);
        }
    }

    static void checkNumbers(String path) throws FileNotFoundException, PositiveNumberException {
        Scanner reader = new Scanner(new File(path));
        System.out.println("Checking " + path);
        while (reader.hasNextInt()) {
            int n = reader.nextInt();
            System.out.println("  read " + n);
            if (n > 0) {
                reader.close();
                throw new PositiveNumberException("Positive number found: " + n);
            }
        }
        reader.close();
        System.out.println("  All numbers are zero or negative");
    }

    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        FileWriter w1 = new FileWriter("sample-files/negatives.txt");
        w1.write("-5 -12 0 -3 -8");
        w1.close();
        FileWriter w2 = new FileWriter("sample-files/mixed.txt");
        w2.write("-4 -9 7 -1");
        w2.close();

        String[] files = {"sample-files/negatives.txt", "sample-files/mixed.txt"};
        for (String f : files) {
            try {
                checkNumbers(f);
            } catch (PositiveNumberException e) {
                System.out.println("  Exception: " + e.getMessage());
            } catch (FileNotFoundException e) {
                System.out.println("  File not found: " + f);
            }
        }
    }
}
