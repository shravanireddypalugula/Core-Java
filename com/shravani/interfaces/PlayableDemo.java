package com.shravani.interfaces;

// Q8: Playable interface with play(); Football, Volleyball and Basketball implement it
public class PlayableDemo {

    interface Playable {
        void play();
    }

    static class Football implements Playable {
        public void play() { System.out.println("Playing Football: dribble and kick the ball into the goal"); }
    }

    static class Volleyball implements Playable {
        public void play() { System.out.println("Playing Volleyball: spike the ball over the net"); }
    }

    static class Basketball implements Playable {
        public void play() { System.out.println("Playing Basketball: shoot the ball through the hoop"); }
    }

    public static void main(String[] args) {
        Playable[] games = {new Football(), new Volleyball(), new Basketball()};
        for (Playable p : games) {
            p.play();
        }
    }
}
