package com.shravani.abstraction;

// Q9: Abstract class Instrument with play() and tune(); Glockenspiel and Violin
public class InstrumentDemo {

    static abstract class Instrument {
        abstract void play();
        abstract void tune();
    }

    static class Glockenspiel extends Instrument {
        void play() { System.out.println("Glockenspiel: striking the metal bars with mallets - ting ting!"); }
        void tune() { System.out.println("Glockenspiel: tuned at the factory by shaving the metal bars"); }
    }

    static class Violin extends Instrument {
        void play() { System.out.println("Violin: drawing the bow across the strings"); }
        void tune() { System.out.println("Violin: turning the pegs to tune the strings to G, D, A and E"); }
    }

    public static void main(String[] args) {
        Instrument[] instruments = {new Glockenspiel(), new Violin()};
        for (Instrument i : instruments) {
            i.tune();
            i.play();
        }
    }
}
