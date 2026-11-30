package com.shravani.objects;

import java.util.ArrayList;

// Q17: Movie class with title, director, actors and reviews; add and get reviews
public class MovieDemo {

    static class Movie {
        private String title;
        private String director;
        private ArrayList<String> actors = new ArrayList<>();
        private ArrayList<String> reviews = new ArrayList<>();

        Movie(String title, String director) {
            this.title = title;
            this.director = director;
        }

        void addActor(String actor) { actors.add(actor); }

        void addReview(String review) {
            reviews.add(review);
            System.out.println("Review added for " + title);
        }

        ArrayList<String> getReviews() { return reviews; }

        void display() {
            System.out.println("Title: " + title);
            System.out.println("Director: " + director);
            System.out.println("Actors: " + actors);
        }
    }

    public static void main(String[] args) {
        Movie m = new Movie("Inception", "Christopher Nolan");
        m.addActor("Leonardo DiCaprio");
        m.addActor("Joseph Gordon-Levitt");
        m.addReview("Mind-bending and brilliant!");
        m.addReview("Great visuals, complex story.");
        m.display();
        System.out.println("Reviews:");
        for (String r : m.getReviews()) {
            System.out.println("  - " + r);
        }
    }
}
