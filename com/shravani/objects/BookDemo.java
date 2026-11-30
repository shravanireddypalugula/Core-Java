package com.shravani.objects;

import java.util.ArrayList;

// Q5: Book class with title, author, ISBN, and methods to add/remove books from a collection
public class BookDemo {

    static class Book {
        private String title;
        private String author;
        private String isbn;
        private static ArrayList<Book> collection = new ArrayList<>();

        Book(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        static void addBook(Book book) {
            collection.add(book);
            System.out.println("Added: " + book.title);
        }

        static void removeBook(Book book) {
            if (collection.remove(book)) {
                System.out.println("Removed: " + book.title);
            } else {
                System.out.println("Book not found");
            }
        }

        static void showBooks() {
            System.out.println("Books in collection:");
            for (Book b : collection) {
                System.out.println("  " + b.title + " by " + b.author + " (ISBN: " + b.isbn + ")");
            }
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Head First Java", "Kathy Sierra", "978-0596009205");
        Book b2 = new Book("Effective Java", "Joshua Bloch", "978-0134685991");
        Book b3 = new Book("Clean Code", "Robert Martin", "978-0132350884");

        Book.addBook(b1);
        Book.addBook(b2);
        Book.addBook(b3);
        Book.showBooks();

        Book.removeBook(b2);
        Book.showBooks();
    }
}
