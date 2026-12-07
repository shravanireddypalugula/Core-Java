package com.shravani.fileio;

import java.io.File;
import java.io.IOException;

// Q2: Get only the files with a given extension from a folder
public class FilesWithExtension {
    public static void main(String[] args) throws IOException {
        // Create a folder with a few sample files of different types
        File folder = new File("sample-files/mixed-folder");
        folder.mkdirs();
        String[] samples = {"notes.txt", "report.txt", "Main.java", "data.csv", "photo.jpg"};
        for (String s : samples) {
            new File(folder, s).createNewFile();   // creates an empty file if it doesn't exist
        }

        String extension = ".txt";
        System.out.println("Files ending with " + extension + " in " + folder.getPath() + ":");
        File[] files = folder.listFiles();
        for (File f : files) {
            if (f.isFile() && f.getName().toLowerCase().endsWith(extension)) {
                System.out.println("  " + f.getName());
            }
        }
    }
}
