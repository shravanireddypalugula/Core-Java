package com.shravani.interfaces;

// Q9: Searchable interface with search(keyword); Document and WebPage implement it differently
public class SearchableDemo {

    interface Searchable {
        boolean search(String keyword);
    }

    // Document: searches line by line and reports the matching line numbers
    static class Document implements Searchable {
        private String[] lines;

        Document(String text) {
            this.lines = text.split("\n");
        }

        public boolean search(String keyword) {
            boolean found = false;
            for (int i = 0; i < lines.length; i++) {
                if (lines[i].toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println("  Document: found '" + keyword + "' on line " + (i + 1));
                    found = true;
                }
            }
            if (!found) System.out.println("  Document: '" + keyword + "' not found");
            return found;
        }
    }

    // WebPage: searches the title and body, and counts how many times the keyword appears
    static class WebPage implements Searchable {
        private String url, title, body;

        WebPage(String url, String title, String body) {
            this.url = url;
            this.title = title;
            this.body = body;
        }

        public boolean search(String keyword) {
            String text = (title + " " + body).toLowerCase();
            String key = keyword.toLowerCase();
            int count = 0, index = text.indexOf(key);
            while (index != -1) {
                count++;
                index = text.indexOf(key, index + 1);
            }
            System.out.println("  WebPage " + url + ": '" + keyword + "' appears " + count + " time(s)");
            return count > 0;
        }
    }

    public static void main(String[] args) {
        Searchable doc = new Document("Java is a programming language.\nIt is used to build apps.\nJava runs on the JVM.");
        Searchable page = new WebPage("www.javalearn.com", "Learn Java", "Java tutorials for beginners. Practice Java daily.");

        String[] keywords = {"Java", "Python"};
        for (String k : keywords) {
            System.out.println("Searching for: " + k);
            doc.search(k);
            page.search(k);
        }
    }
}
