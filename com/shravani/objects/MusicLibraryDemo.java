package com.shravani.objects;

import java.util.ArrayList;
import java.util.Random;

// Q15: MusicLibrary class with songs; add/remove songs and play a random song
public class MusicLibraryDemo {

    static class MusicLibrary {
        private ArrayList<String> songs = new ArrayList<>();
        private Random random = new Random();

        void addSong(String song) {
            songs.add(song);
            System.out.println("Added: " + song);
        }

        void removeSong(String song) {
            if (songs.remove(song)) System.out.println("Removed: " + song);
            else System.out.println("Song not found: " + song);
        }

        void playRandomSong() {
            if (songs.isEmpty()) {
                System.out.println("No songs in the library");
                return;
            }
            String song = songs.get(random.nextInt(songs.size()));
            System.out.println("Now playing: " + song);
        }
    }

    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();
        library.addSong("Song A");
        library.addSong("Song B");
        library.addSong("Song C");
        library.addSong("Song D");
        library.removeSong("Song B");
        library.playRandomSong();
        library.playRandomSong();
    }
}
