package com.shravani.fileio;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

// Q7: Find the last modified date of a file
public class LastModifiedDate {
    public static void main(String[] args) throws IOException {
        new File("sample-files").mkdirs();
        File file = new File("sample-files/modified.txt");
        file.createNewFile();

        long millis = file.lastModified();   // milliseconds since 1 Jan 1970
        SimpleDateFormat format = new SimpleDateFormat("dd MMM yyyy, hh:mm:ss a");
        System.out.println("File: " + file.getPath());
        System.out.println("Last modified: " + format.format(new Date(millis)));
    }
}
