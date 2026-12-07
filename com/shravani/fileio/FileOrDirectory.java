package com.shravani.fileio;

import java.io.File;
import java.io.IOException;

// Q5: Check whether a path is a folder (directory) or a file
public class FileOrDirectory {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        new File("sample-files/check.txt").createNewFile();

        String[] paths = {"sample-files", "sample-files/check.txt", "sample-files/missing.txt"};
        for (String p : paths) {
            File f = new File(p);
            if (f.isDirectory()) {
                System.out.println(p + " is a directory");
            } else if (f.isFile()) {
                System.out.println(p + " is a file");
            } else {
                System.out.println(p + " does not exist");
            }
        }
    }
}
