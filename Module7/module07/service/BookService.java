package org.example.module07.service;

import javafx.collections.ObservableList;
import org.example.module07.dao.BookDAO;
import org.example.module07.dao.impl.BookDAOImpl;
import org.example.module07.model.Book;

public class BookService {
    private final BookDAO bookDao = new BookDAOImpl();

    public void addBook(Book book) {
        validateBook(book);
        bookDao.addBook(book);
    }

    public ObservableList<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }

    public void updateBook(Book book) {
        validateBook(book);
        bookDao.updateBook(book);
    }

    public void deleteBook(int bookId) {
        bookDao.deleteBook(bookId);
    }

    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank() || book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("All book fields must be filled.");
        }
        if (!Double.isFinite(book.getPrice()) || book.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        if (book.getStock() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
    }
}