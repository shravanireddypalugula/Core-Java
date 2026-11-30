package com.shravani.objects;

import java.util.ArrayList;

// Q11: Library class with a collection of books and methods to add/remove books
public class LibraryDemo {

    static class Book {
        String title;
        String author;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String toString() { return title + " by " + author; }
    }

    static class Library {
        private ArrayList<Book> books = new ArrayList<>();

        void addBook(Book b) {
            books.add(b);
            System.out.println("Added: " + b);
        }

        void removeBook(String title) {
            for (Book b : books) {
                if (b.title.equalsIgnoreCase(title)) {
                    books.remove(b);
                    System.out.println("Removed: " + b);
                    return;
                }
            }
            System.out.println("Not found: " + title);
        }

        void showBooks() {
            System.out.println("Library has " + books.size() + " books: " + books);
        }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book("Ramayana", "Valmiki"));
        lib.addBook(new Book("Mahabharata", "Vyasa"));
        lib.addBook(new Book("Gitanjali", "Tagore"));
        lib.showBooks();
        lib.removeBook("Mahabharata");
        lib.showBooks();
    }
}
