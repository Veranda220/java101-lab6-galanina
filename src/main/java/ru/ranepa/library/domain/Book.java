package ru.ranepa.library.domain;

public class Book extends LibraryItem {
    private String author;
    private int year;

    public Book(String title, int inventoryNumber, String author, int year) {
        super(title, inventoryNumber);
        this.author = author;
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String getInfo() {
        String status = isIssued() ? "выдана" : "в наличии";
        return "Книга: " + getTitle() + ", автор: " + author + ", год: " + year +
                ", инв. номер: " + getInventoryNumber() + ", статус: " + status;
    }
}
