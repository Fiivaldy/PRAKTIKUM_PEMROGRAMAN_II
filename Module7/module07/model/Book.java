package org.example.module07.model;

public class Book {
    private final int bookId;
    private final String title;
    private final String author;
    private final double price;
    private final int stock;

    public Book(int bookId, String title, String author, double price, int stock) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}