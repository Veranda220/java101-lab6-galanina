package ru.ranepa.library.domain;

public class Book extends LibraryItem {
    private String author;
    private int year;

    public Book(String title, int inventoryNumber, String author, int year) {
        super(title, inventoryNumber);
        this.author = author;
        this.year = year;
    }

    public String getAuthor() { return author; }

    @Override
    public String getInfo() {
        return "Book: " + getTitle() + ", Author: " + author + ", Year: " + year +
                (isIssued() ? " (Issued)" : " (Available)");

    }
}
