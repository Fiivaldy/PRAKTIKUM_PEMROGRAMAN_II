package org.example.module07.dao;

import javafx.collections.ObservableList;
import org.example.module07.model.Book;

public interface BookDAO {
    void addBook(Book book);
    ObservableList<Book> findAllBooks();
    void updateBook(Book book);
    void deleteBook(int bookId);
}