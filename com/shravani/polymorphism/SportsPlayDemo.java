package com.shravani.polymorphism;

// Q5: Sports with play(); Football, Basketball and Rugby override it
public class SportsPlayDemo {

    static class Sports {
        void play() { System.out.println("Playing a sport"); }
    }

    static class Football extends Sports {
        @Override
        void play() { System.out.println("Playing football: kick the ball into the goal!"); }
    }

    static class Basketball extends Sports {
        @Override
        void play() { System.out.println("Playing basketball: shoot the ball through the hoop!"); }
    }

    static class Rugby extends Sports {
        @Override
        void play() { System.out.println("Playing rugby: carry the ball over the try line!"); }
    }

    public static void main(String[] args) {
        Sports[] sports = {new Football(), new Basketball(), new Rugby()};
        for (Sports s : sports) {
            s.play();
        }
    }
}
