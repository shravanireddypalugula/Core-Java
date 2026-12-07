package com.shravani.fileio;

import java.io.File;
import java.io.IOException;

// Q3: Check whether a file or folder exists
public class FileExists {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        new File("sample-files/exists.txt").createNewFile();

        String[] paths = {"sample-files/exists.txt", "sample-files", "sample-files/nothing-here.txt"};
        for (String p : paths) {
            File f = new File(p);
            System.out.println(p + " exists? " + f.exists());
        }
    }
}
