package LabsProgramming;

public class Book {
    String title;
    String author;
    int pages;
    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
    String getInfo() {
        return title + ", " + author + ", " + pages;
    }
}