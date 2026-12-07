package com.shravani.fileio;

import java.io.File;

// Q1: List all file and folder names in a directory
public class ListDirectory {
    public static void main(String[] args) {
        File folder = new File(".");          // "." = the current folder
        System.out.println("Contents of: " + folder.getAbsolutePath());

        String[] names = folder.list();
        if (names == null) {
            System.out.println("Not a folder, or it can't be read");
            return;
        }
        for (String name : names) {
            File item = new File(folder, name);
            System.out.println((item.isDirectory() ? "[Folder] " : "[File]   ") + name);
        }
        System.out.println("Total: " + names.length + " item(s)");
    }
}
