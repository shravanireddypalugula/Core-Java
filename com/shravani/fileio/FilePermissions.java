package com.shravani.fileio;

import java.io.File;
import java.io.IOException;

// Q4: Check whether a file or folder can be read and written
public class FilePermissions {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        File file = new File("sample-files/permissions.txt");
        file.createNewFile();

        System.out.println("File: " + file.getPath());
        System.out.println("  Can read?  " + file.canRead());
        System.out.println("  Can write? " + file.canWrite());

        file.setWritable(false);     // make it read-only
        System.out.println("After setWritable(false):");
        System.out.println("  Can read?  " + file.canRead());
        System.out.println("  Can write? " + file.canWrite());
        file.setWritable(true);      // put it back

        File folder = new File("sample-files");
        System.out.println("Folder: " + folder.getPath());
        System.out.println("  Can read?  " + folder.canRead());
        System.out.println("  Can write? " + folder.canWrite());
    }
}
