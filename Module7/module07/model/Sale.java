package org.example.module07.model;

import java.time.LocalDate;

public class Sale {
    private final int saleId;
    private final int bookId;
    private final int customerId;
    private final int quantity;
    private final double price;
    private final LocalDate saleDate;
    private final String bookTitle;
    private final String customerEmail;

    public Sale(int saleId, int bookId, int customerId, int quantity, double price, LocalDate saleDate, String bookTitle, String customerEmail) {
        this.saleId = saleId;
        this.bookId = bookId;
        this.customerId = customerId;
        this.quantity = quantity;
        this.price = price;
        this.saleDate = saleDate;
        this.bookTitle = bookTitle;
        this.customerEmail = customerEmail;
    }

    public int getSaleId() {
        return saleId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }
}